package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AgentActionTicket
import com.example.data.AgentTaskStatus
import com.example.data.AppDestination
import com.example.data.ChatMessage
import com.example.data.ConversationalTone
import com.example.data.DemoGuestPersona
import com.example.data.HotelCatalog
import com.example.data.HotelConciergeRepository
import com.example.data.InferenceState
import com.example.data.MessageSender
import com.example.data.ShowcaseScenario
import com.example.ui.theme.HotelColorPalette
import com.example.ui.theme.UiPlatformMode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

private const val TAG = "ConciergeViewModel"
private const val INFERENCE_TIMEOUT_MS = 60_000L

data class ConciergeUiState(
    val selectedTab: AppDestination = AppDestination.GUEST_DEMO,
    val personas: List<DemoGuestPersona> = HotelCatalog.demoPersonas,
    val activePersona: DemoGuestPersona = HotelCatalog.demoPersonas.first(),
    val activeTone: ConversationalTone = HotelCatalog.demoPersonas.first().defaultTone,
    val messages: List<ChatMessage> = emptyList(),
    val draftInput: String = "",
    val inferenceState: InferenceState = InferenceState.Idle,
    val isAiAgentOnline: Boolean = true,
    val agentTickets: List<AgentActionTicket> = emptyList(),
    val suggestedReplies: List<String> = emptyList(),
    val showAgentTasksSheet: Boolean = false,
    val isPresenterMode: Boolean = false,
    val activeScenarioIndex: Int = 0,
    val completedScenarioIds: Set<String> = emptySet(),
    val totalQuestionsAnswered: Int = 0,
    val lastLatencyMs: Long? = null,
    val showCustomizeGuestDialog: Boolean = false,
    val activePalette: HotelColorPalette = HotelColorPalette.EMERALD_GOLD,
    val platformMode: UiPlatformMode = UiPlatformMode.ANDROID,
    val showAppearanceSheet: Boolean = false
) {
    val activeScenario: ShowcaseScenario?
        get() = HotelCatalog.showcaseScenarios.getOrNull(activeScenarioIndex)

    val isBusy: Boolean
        get() = inferenceState is InferenceState.Loading || inferenceState is InferenceState.Streaming

    val confirmedTicketCount: Int
        get() = agentTickets.count { it.status == AgentTaskStatus.CONFIRMED }
}

class ConciergeViewModel(
    private val repository: HotelConciergeRepository = HotelConciergeRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ConciergeUiState())
    val uiState: StateFlow<ConciergeUiState> = _uiState.asStateFlow()

    private var activeInferenceJob: Job? = null

    init {
        val initial = _uiState.value
        seedWelcomeMessage(initial.activePersona, initial.activeTone)
    }

    fun selectTab(destination: AppDestination) {
        _uiState.update { it.copy(selectedTab = destination) }
    }

    fun updateDraftInput(value: String) {
        _uiState.update { it.copy(draftInput = value) }
    }

    fun openCustomizeGuestDialog() {
        _uiState.update { it.copy(showCustomizeGuestDialog = true) }
    }

    fun dismissCustomizeGuestDialog() {
        _uiState.update { it.copy(showCustomizeGuestDialog = false) }
    }

    fun openAgentTasksSheet() {
        _uiState.update { it.copy(showAgentTasksSheet = true) }
    }

    fun dismissAgentTasksSheet() {
        _uiState.update { it.copy(showAgentTasksSheet = false) }
    }

    fun openAppearanceSheet() {
        _uiState.update { it.copy(showAppearanceSheet = true) }
    }

    fun dismissAppearanceSheet() {
        _uiState.update { it.copy(showAppearanceSheet = false) }
    }

    fun selectPalette(palette: HotelColorPalette) {
        _uiState.update { it.copy(activePalette = palette) }
    }

    fun selectPlatformMode(mode: UiPlatformMode) {
        _uiState.update { it.copy(platformMode = mode) }
    }

    fun selectTone(tone: ConversationalTone) {
        if (tone == _uiState.value.activeTone) return
        activeInferenceJob?.cancel()
        repository.resetSession()

        _uiState.update { state ->
            state.copy(
                activeTone = tone,
                inferenceState = InferenceState.Idle,
                suggestedReplies = emptyList(),
                messages = listOf(createWelcomeMessage(state.activePersona, tone))
            )
        }
    }

    fun toggleAiAgentMode() {
        _uiState.update { state ->
            val nextOnline = !state.isAiAgentOnline
            val statusNotice = ChatMessage(
                id = UUID.randomUUID().toString(),
                sender = MessageSender.CONCIERGE,
                text = if (nextOnline) {
                    "**Aurelia AI Agent resumed** in **${state.activeTone.displayName}** tone. Autonomous hotel Q&A and instant PMS booking actions are active for ${state.activePersona.roomNumber}."
                } else {
                    "**Human Front Desk takeover active.** The AI Agent is paused—messages sent below will reply directly as live Front Desk staff."
                },
                timestampLabel = currentTimeLabel(),
                agentStepLabel = if (nextOnline) "AI Agent • ${state.activeTone.displayName}" else "Human Handoff Activated",
                isStaffMessage = !nextOnline
            )
            state.copy(
                isAiAgentOnline = nextOnline,
                messages = state.messages + statusNotice
            )
        }
    }

    fun toggleTicketStatus(ticketId: String) {
        _uiState.update { state ->
            val updatedTickets = state.agentTickets.map { ticket ->
                if (ticket.ticketId == ticketId) {
                    val nextStatus = if (ticket.status == AgentTaskStatus.CONFIRMED) {
                        AgentTaskStatus.CANCELLED
                    } else {
                        AgentTaskStatus.CONFIRMED
                    }
                    ticket.copy(status = nextStatus)
                } else {
                    ticket
                }
            }
            state.copy(agentTickets = updatedTickets)
        }
    }

    fun customizeActivePersona(newFullName: String, additionalPreference: String) {
        val trimmedName = newFullName.trim()
        val trimmedPref = additionalPreference.trim()
        if (trimmedName.isEmpty()) return

        val parts = trimmedName.split(" ").filter { it.isNotBlank() }
        val initials = parts.take(2).joinToString("") { it.first().uppercaseChar().toString() }
            .ifEmpty { "G" }
        val greetingName = if (parts.size >= 2) parts.first() else trimmedName

        val current = _uiState.value.activePersona
        val updatedPrefs = if (trimmedPref.isNotEmpty() && !current.preferences.contains(trimmedPref)) {
            listOf(trimmedPref) + current.preferences
        } else {
            current.preferences
        }

        val updatedPersona = current.copy(
            fullName = trimmedName,
            preferredGreetingName = greetingName,
            avatarInitials = initials,
            preferences = updatedPrefs
        )

        activeInferenceJob?.cancel()
        repository.resetSession()

        _uiState.update { state ->
            val updatedList = state.personas.map { persona ->
                if (persona.id == updatedPersona.id) updatedPersona else persona
            }
            state.copy(
                personas = updatedList,
                activePersona = updatedPersona,
                showCustomizeGuestDialog = false,
                inferenceState = InferenceState.Idle,
                suggestedReplies = emptyList(),
                messages = listOf(createWelcomeMessage(updatedPersona, state.activeTone))
            )
        }
    }

    fun selectPersona(personaId: String, navigateToChat: Boolean = false) {
        val target = _uiState.value.personas.firstOrNull { it.id == personaId } ?: return
        val changed = target.id != _uiState.value.activePersona.id
        if (changed) {
            activeInferenceJob?.cancel()
            repository.resetSession()
        }
        val nextTone = if (changed) target.defaultTone else _uiState.value.activeTone
        _uiState.update { state ->
            state.copy(
                activePersona = target,
                activeTone = nextTone,
                selectedTab = if (navigateToChat) AppDestination.CONCIERGE else state.selectedTab,
                inferenceState = if (changed) InferenceState.Idle else state.inferenceState,
                suggestedReplies = if (changed) emptyList() else state.suggestedReplies,
                messages = if (changed) listOf(createWelcomeMessage(target, nextTone)) else state.messages
            )
        }
    }

    fun resetDemonstration() {
        activeInferenceJob?.cancel()
        repository.resetSession()
        val freshPersonas = HotelCatalog.demoPersonas
        val activeId = _uiState.value.activePersona.id
        val resetPersona = freshPersonas.firstOrNull { it.id == activeId } ?: freshPersonas.first()
        val resetTone = resetPersona.defaultTone
        _uiState.update { state ->
            state.copy(
                personas = freshPersonas,
                activePersona = resetPersona,
                activeTone = resetTone,
                messages = listOf(createWelcomeMessage(resetPersona, resetTone)),
                draftInput = "",
                inferenceState = InferenceState.Idle,
                isAiAgentOnline = true,
                agentTickets = emptyList(),
                suggestedReplies = emptyList(),
                isPresenterMode = false,
                activeScenarioIndex = 0
            )
        }
    }

    fun startGuidedClientDemo() {
        val firstScenario = HotelCatalog.showcaseScenarios.first()
        runShowcaseScenario(firstScenario)
    }

    fun runShowcaseScenario(scenario: ShowcaseScenario) {
        val scenarioIdx = HotelCatalog.showcaseScenarios.indexOfFirst { it.id == scenario.id }
            .coerceAtLeast(0)
        val targetPersona = _uiState.value.personas.firstOrNull { it.id == scenario.targetPersonaId }
            ?: _uiState.value.activePersona

        val personaChanged = targetPersona.id != _uiState.value.activePersona.id
        if (personaChanged) {
            activeInferenceJob?.cancel()
            repository.resetSession()
        }
        val targetTone = targetPersona.defaultTone

        _uiState.update { state ->
            state.copy(
                selectedTab = AppDestination.CONCIERGE,
                activePersona = targetPersona,
                activeTone = targetTone,
                isAiAgentOnline = true,
                isPresenterMode = true,
                activeScenarioIndex = scenarioIdx,
                completedScenarioIds = state.completedScenarioIds + scenario.id,
                messages = if (personaChanged) {
                    listOf(createWelcomeMessage(targetPersona, targetTone))
                } else {
                    state.messages
                }
            )
        }

        sendUserMessage(
            rawPrompt = scenario.guestPrompt,
            scenarioTag = "${scenario.stepNumber}/${HotelCatalog.showcaseScenarios.size} • ${scenario.capabilityTag}"
        )
    }

    fun advanceToNextDemoScenario() {
        val scenarios = HotelCatalog.showcaseScenarios
        val nextIndex = (_uiState.value.activeScenarioIndex + 1) % scenarios.size
        runShowcaseScenario(scenarios[nextIndex])
    }

    fun exitPresenterMode() {
        _uiState.update { it.copy(isPresenterMode = false) }
    }

    fun askFromDirectory(question: String) {
        _uiState.update { it.copy(selectedTab = AppDestination.CONCIERGE, isAiAgentOnline = true) }
        sendUserMessage(question)
    }

    fun sendCurrentDraft() {
        val text = _uiState.value.draftInput.trim()
        if (text.isEmpty() || _uiState.value.isBusy) return
        _uiState.update { it.copy(draftInput = "") }

        if (!_uiState.value.isAiAgentOnline) {
            val staffMessage = ChatMessage(
                id = UUID.randomUUID().toString(),
                sender = MessageSender.CONCIERGE,
                text = text,
                timestampLabel = currentTimeLabel(),
                agentStepLabel = "Front Desk Staff • Live Reply",
                isStaffMessage = true
            )
            _uiState.update { it.copy(messages = it.messages + staffMessage) }
            return
        }

        sendUserMessage(text)
    }

    fun retryLastFailedPrompt() {
        val errorState = _uiState.value.inferenceState as? InferenceState.Error ?: return
        sendUserMessage(errorState.failedPrompt)
    }

    fun sendUserMessage(rawPrompt: String, scenarioTag: String? = null) {
        val prompt = rawPrompt.trim()
        if (prompt.isEmpty()) return

        activeInferenceJob?.cancel()

        val guest = _uiState.value.activePersona
        val tone = _uiState.value.activeTone
        val nowLabel = currentTimeLabel()
        val guestMessage = ChatMessage(
            id = UUID.randomUUID().toString(),
            sender = MessageSender.GUEST,
            text = prompt,
            timestampLabel = nowLabel,
            scenarioTag = scenarioTag
        )
        val botMessageId = UUID.randomUUID().toString()
        val placeholderBotMessage = ChatMessage(
            id = botMessageId,
            sender = MessageSender.CONCIERGE,
            text = "",
            timestampLabel = nowLabel,
            isStreaming = true,
            scenarioTag = scenarioTag
        )

        _uiState.update { state ->
            state.copy(
                isAiAgentOnline = true,
                messages = state.messages + guestMessage + placeholderBotMessage,
                inferenceState = InferenceState.Loading
            )
        }

        activeInferenceJob = viewModelScope.launch {
            val startedAt = System.currentTimeMillis()
            try {
                val result = withTimeout(INFERENCE_TIMEOUT_MS) {
                    repository.sendAgentMessage(guest, tone, prompt)
                }

                val elapsed = System.currentTimeMillis() - startedAt
                val newTicket = result.actionTicket

                _uiState.update { state ->
                    val updatedTickets = if (newTicket != null) {
                        listOf(newTicket) + state.agentTickets
                    } else {
                        state.agentTickets
                    }

                    val updatedPersona = if (newTicket != null) {
                        val itineraryEntry =
                            "AI Agent Confirmed • ${newTicket.title}: ${newTicket.summary} (${newTicket.scheduledTime})"
                        state.activePersona.copy(
                            itinerary = listOf(itineraryEntry) + state.activePersona.itinerary
                        )
                    } else {
                        state.activePersona
                    }

                    val updatedPersonas = state.personas.map { p ->
                        if (p.id == updatedPersona.id) updatedPersona else p
                    }

                    state.copy(
                        personas = updatedPersonas,
                        activePersona = updatedPersona,
                        inferenceState = InferenceState.Idle,
                        agentTickets = updatedTickets,
                        suggestedReplies = result.suggestedReplies,
                        totalQuestionsAnswered = state.totalQuestionsAnswered + 1,
                        lastLatencyMs = elapsed,
                        messages = state.messages.map { msg ->
                            if (msg.id == botMessageId) {
                                msg.copy(
                                    text = result.reply,
                                    isStreaming = false,
                                    latencyMs = elapsed,
                                    agentStepLabel = result.agentStepLabel,
                                    actionTicketId = newTicket?.ticketId
                                )
                            } else {
                                msg
                            }
                        }
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Concierge Agent timed out after ${INFERENCE_TIMEOUT_MS}ms", e)
                handleInferenceError(
                    botMessageId = botMessageId,
                    failedPrompt = prompt,
                    errorMessage = "The AI Agent timed out after 60 seconds. Please check your connection and retry."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Firebase AI Logic agent turn failed", e)
                handleInferenceError(
                    botMessageId = botMessageId,
                    failedPrompt = prompt,
                    errorMessage = e.localizedMessage
                        ?: "Unable to reach Aurelia AI Agent right now. Please try again."
                )
            }
        }
    }

    private fun handleInferenceError(
        botMessageId: String,
        failedPrompt: String,
        errorMessage: String
    ) {
        _uiState.update { state ->
            state.copy(
                inferenceState = InferenceState.Error(
                    message = errorMessage,
                    failedPrompt = failedPrompt
                ),
                messages = state.messages.filterNot { it.id == botMessageId && it.text.isBlank() }
                    .map { msg ->
                        if (msg.id == botMessageId) {
                            msg.copy(isStreaming = false, isError = true)
                        } else {
                            msg
                        }
                    }
            )
        }
    }

    private fun seedWelcomeMessage(persona: DemoGuestPersona, tone: ConversationalTone) {
        _uiState.update { it.copy(messages = listOf(createWelcomeMessage(persona, tone))) }
    }

    private fun createWelcomeMessage(
        persona: DemoGuestPersona,
        tone: ConversationalTone
    ): ChatMessage {
        val formattedGreeting = String.format(
            persona.welcomeGreeting,
            persona.preferredGreetingName,
            persona.roomNumber,
            persona.suiteName,
            persona.loyaltyTier
        )
        return ChatMessage(
            id = "welcome_${persona.id}_${tone.name}_${System.currentTimeMillis()}",
            sender = MessageSender.CONCIERGE,
            text = formattedGreeting,
            timestampLabel = currentTimeLabel(),
            agentStepLabel = "${tone.displayName} Tone • ${persona.roomNumber}"
        )
    }

    private fun currentTimeLabel(): String {
        return SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
    }
}
