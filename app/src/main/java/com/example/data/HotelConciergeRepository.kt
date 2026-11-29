package com.example.data

import com.google.firebase.Firebase
import com.google.firebase.ai.Chat
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

class HotelConciergeRepository {

    private var cachedPersonaSignature: String? = null
    private var cachedModel: GenerativeModel? = null
    private var activeChat: Chat? = null

    private val agentTurnSchema = Schema.obj(
        properties = mapOf(
            "reply" to Schema.string(
                description = "Warm, concise 5-star hotel concierge reply to the guest in the guest's language, with optional **bold** highlights."
            ),
            "agentStepLabel" to Schema.string(
                description = "Short 4 to 7 word operational label describing what the AI Agent verified or dispatched."
            ),
            "suggestedReplies" to Schema.array(
                items = Schema.string(),
                description = "2 to 3 short contextual follow-up messages the customer can tap next (under 45 characters each)."
            ),
            "actionType" to Schema.enumeration(
                values = listOf(
                    "NONE",
                    "ROOM_SERVICE",
                    "SPA_BOOKING",
                    "LATE_CHECKOUT",
                    "AIRPORT_TRANSFER",
                    "DINING_RESERVATION",
                    "HOUSEKEEPING"
                ),
                description = "Set to NONE for informational answers, or the matching hotel service type when executing a guest order, booking, extension, or request."
            ),
            "actionTitle" to Schema.string(
                description = "Short confirmation title when actionType is not NONE, e.g., 'Late Checkout Confirmed'."
            ),
            "actionDepartment" to Schema.string(
                description = "Hotel department handling the ticket, e.g., 'Front Desk PMS', 'Soraia In-Room Dining', 'Aurelia Thermal Spa'."
            ),
            "actionSummary" to Schema.string(
                description = "Specific details of the executed hotel service or booking."
            ),
            "actionScheduledTime" to Schema.string(
                description = "Confirmed time or ETA for the service, e.g., 'Dec 2 • 3:00 PM' or 'Estimated 25–30 min'."
            ),
            "actionPriceNote" to Schema.string(
                description = "Exact price or complimentary loyalty benefit applied, e.g., 'Complimentary (Aurelia Platinum)'."
            ),
            "actionTicketId" to Schema.string(
                description = "Unique hotel dispatch code like 'AUR-4821'."
            )
        ),
        optionalProperties = listOf(
            "actionTitle",
            "actionDepartment",
            "actionSummary",
            "actionScheduledTime",
            "actionPriceNote",
            "actionTicketId"
        )
    )

    private fun personaSignature(guest: DemoGuestPersona, tone: ConversationalTone): String {
        return "${guest.id}|${tone.name}|${guest.fullName}|${guest.roomNumber}|${guest.preferences.joinToString(",")}"
    }

    private fun getOrCreateChat(guest: DemoGuestPersona, tone: ConversationalTone): Chat {
        val signature = personaSignature(guest, tone)
        if (activeChat == null || cachedPersonaSignature != signature) {
            val model = Firebase.ai.generativeModel(
                modelName = MODEL_NAME,
                generationConfig = generationConfig {
                    temperature = 0.55f
                    topP = 0.9f
                    responseMimeType = "application/json"
                    responseSchema = agentTurnSchema
                },
                systemInstruction = content {
                    text(HotelCatalog.buildSystemPrompt(guest, tone))
                }
            )
            cachedModel = model
            cachedPersonaSignature = signature
            activeChat = model.startChat()
        }
        return checkNotNull(activeChat)
    }

    suspend fun sendAgentMessage(
        guest: DemoGuestPersona,
        tone: ConversationalTone,
        message: String
    ): AgentTurnResult {
        val chat = getOrCreateChat(guest, tone)
        val response = chat.sendMessage(message)
        val rawJson = response.text?.trim()
            ?: throw IllegalStateException("AI Concierge Agent returned an empty response.")

        return parseAgentTurn(rawJson, guest)
    }

    private fun parseAgentTurn(rawJson: String, guest: DemoGuestPersona): AgentTurnResult {
        val json = JSONObject(rawJson)
        val reply = json.optString("reply").trim()
        if (reply.isEmpty()) {
            throw IllegalStateException("AI Concierge Agent returned an empty reply.")
        }

        val stepLabel = json.optString("agentStepLabel")
            .trim()
            .ifEmpty { "Verified ${guest.roomNumber} Folio" }

        val suggestionsArray = json.optJSONArray("suggestedReplies")
        val suggestedReplies = buildList {
            if (suggestionsArray != null) {
                for (i in 0 until suggestionsArray.length()) {
                    val item = suggestionsArray.optString(i).trim()
                    if (item.isNotEmpty()) add(item)
                }
            }
        }.take(3)

        val rawActionType = json.optString("actionType", "NONE").uppercase(Locale.US)
        val actionType = runCatching { AgentActionType.valueOf(rawActionType) }
            .getOrDefault(AgentActionType.NONE)

        val ticket = if (actionType != AgentActionType.NONE) {
            val ticketId = json.optString("actionTicketId")
                .trim()
                .ifEmpty { "AUR-${Random.nextInt(1000, 9999)}" }
            val title = json.optString("actionTitle")
                .trim()
                .ifEmpty { defaultTitleFor(actionType) }
            val department = json.optString("actionDepartment")
                .trim()
                .ifEmpty { defaultDepartmentFor(actionType) }
            val summary = json.optString("actionSummary")
                .trim()
                .ifEmpty { "Confirmed for ${guest.fullName} (${guest.roomNumber})" }
            val scheduledTime = json.optString("actionScheduledTime")
                .trim()
                .ifEmpty { "Confirmed • Today" }
            val priceNote = json.optString("actionPriceNote")
                .trim()
                .ifEmpty { guest.loyaltyTier }

            AgentActionTicket(
                ticketId = ticketId,
                type = actionType,
                title = title,
                department = department,
                summary = summary,
                scheduledTime = scheduledTime,
                priceNote = priceNote,
                guestName = guest.fullName,
                roomNumber = guest.roomNumber,
                createdAt = SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date()),
                status = AgentTaskStatus.CONFIRMED
            )
        } else {
            null
        }

        return AgentTurnResult(
            reply = reply,
            agentStepLabel = stepLabel,
            suggestedReplies = suggestedReplies,
            actionTicket = ticket
        )
    }

    private fun defaultTitleFor(type: AgentActionType): String = when (type) {
        AgentActionType.ROOM_SERVICE -> "In-Room Dining Order Placed"
        AgentActionType.SPA_BOOKING -> "Thermal Spa Appointment Booked"
        AgentActionType.LATE_CHECKOUT -> "Late Checkout Confirmed"
        AgentActionType.AIRPORT_TRANSFER -> "Chauffeur Transfer Scheduled"
        AgentActionType.DINING_RESERVATION -> "Restaurant Table Reserved"
        AgentActionType.HOUSEKEEPING -> "Housekeeping Request Dispatched"
        AgentActionType.NONE -> "Concierge Update"
    }

    private fun defaultDepartmentFor(type: AgentActionType): String = when (type) {
        AgentActionType.ROOM_SERVICE -> "Soraia In-Room Dining"
        AgentActionType.SPA_BOOKING -> "Aurelia Thermal Spa"
        AgentActionType.LATE_CHECKOUT -> "Front Desk PMS"
        AgentActionType.AIRPORT_TRANSFER -> "Bell & Chauffeur Desk"
        AgentActionType.DINING_RESERVATION -> "Soraia Coastal Kitchen"
        AgentActionType.HOUSEKEEPING -> "Suite Housekeeping"
        AgentActionType.NONE -> "Concierge Desk"
    }

    fun resetSession() {
        activeChat = null
        cachedModel = null
        cachedPersonaSignature = null
    }

    companion object {
        private const val MODEL_NAME = "gemini-3.8-flash"
    }
}
