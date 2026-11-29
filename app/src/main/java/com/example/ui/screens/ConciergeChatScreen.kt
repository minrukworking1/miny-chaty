package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.RoomService
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Slideshow
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AgentActionTicket
import com.example.data.ChatMessage
import com.example.data.DemoGuestPersona
import com.example.data.HotelCatalog
import com.example.data.InferenceState
import com.example.data.MessageSender
import com.example.data.ShowcaseScenario
import com.example.ui.ConciergeUiState
import com.example.ui.components.ActiveGuestContextChip
import com.example.ui.components.AgentActionTicketCard
import com.example.ui.components.AgentLiveStatusStrip
import com.example.ui.components.AgentTasksBottomSheet
import com.example.ui.components.AgentThinkingIndicator
import com.example.ui.components.FormattedConciergeText

@Composable
fun ConciergeChatScreen(
    uiState: ConciergeUiState,
    onDraftChange: (String) -> Unit,
    onSendDraft: () -> Unit,
    onQuickPromptClick: (String) -> Unit,
    onResetDemo: () -> Unit,
    onOpenGuestProfile: () -> Unit,
    onOpenShowcase: () -> Unit,
    onNextDemoScenario: () -> Unit,
    onExitPresenterMode: () -> Unit,
    onRetryError: () -> Unit,
    onToggleAiAgentMode: () -> Unit,
    onOpenAgentTasks: () -> Unit,
    onDismissAgentTasks: () -> Unit,
    onToggleTicketStatus: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val ticketsById = remember(uiState.agentTickets) {
        uiState.agentTickets.associateBy { it.ticketId }
    }

    LaunchedEffect(uiState.messages.size, uiState.messages.lastOrNull()?.text?.length) {
        if (uiState.messages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.messages.lastIndex)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
    ) {
        ConciergeTopHeader(
            guest = uiState.activePersona,
            activeTone = uiState.activeTone,
            onOpenGuestProfile = onOpenGuestProfile,
            onOpenShowcase = onOpenShowcase,
            onResetDemo = onResetDemo
        )

        AgentLiveStatusStrip(
            isAiOnline = uiState.isAiAgentOnline,
            confirmedTicketCount = uiState.confirmedTicketCount,
            onOpenTasks = onOpenAgentTasks,
            onToggleMode = onToggleAiAgentMode
        )

        AnimatedVisibility(
            visible = uiState.isPresenterMode && uiState.activeScenario != null,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            uiState.activeScenario?.let { scenario ->
                PresenterWalkthroughBanner(
                    scenario = scenario,
                    totalSteps = HotelCatalog.showcaseScenarios.size,
                    isBusy = uiState.isBusy,
                    onNextScenario = onNextDemoScenario,
                    onExit = onExitPresenterMode
                )
            }
        }

        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .testTag("chat_message_list")
        ) {
            item(key = "hotel_welcome_hero") {
                HotelConciergeHeroStrip(
                    guest = uiState.activePersona,
                    onOpenGuestProfile = onOpenGuestProfile
                )
            }

            items(
                items = uiState.messages,
                key = { it.id }
            ) { message ->
                ChatMessageBubble(
                    message = message,
                    guestInitials = uiState.activePersona.avatarInitials,
                    roomNumber = uiState.activePersona.roomNumber,
                    linkedTicket = message.actionTicketId?.let { ticketsById[it] },
                    onToggleTicketStatus = onToggleTicketStatus
                )
            }

            val errorState = uiState.inferenceState as? InferenceState.Error
            if (errorState != null) {
                item(key = "inference_error_banner") {
                    ConciergeErrorCard(
                        message = errorState.message,
                        onRetry = onRetryError
                    )
                }
            }
        }

        val quickChips = remember(uiState.suggestedReplies, uiState.activePersona.id) {
            (uiState.suggestedReplies + uiState.activePersona.sampleQuestions.take(2) + HotelCatalog.quickChatChips)
                .distinct()
        }

        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 3.dp,
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, bottom = 12.dp)
            ) {
                if (uiState.isAiAgentOnline) {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(items = quickChips, key = { it }) { topic ->
                            val isAiSuggested = uiState.suggestedReplies.contains(topic)
                            AssistChip(
                                onClick = { if (!uiState.isBusy) onQuickPromptClick(topic) },
                                enabled = !uiState.isBusy,
                                leadingIcon = if (isAiSuggested) {
                                    {
                                        Icon(
                                            imageVector = Icons.Filled.AutoAwesome,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(15.dp)
                                        )
                                    }
                                } else null,
                                label = {
                                    Text(
                                        text = topic,
                                        style = MaterialTheme.typography.labelLarge,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = AssistChipDefaults.assistChipColors(
                                    containerColor = if (isAiSuggested) {
                                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant
                                    },
                                    labelColor = MaterialTheme.colorScheme.onSurface
                                ),
                                border = AssistChipDefaults.assistChipBorder(
                                    enabled = !uiState.isBusy,
                                    borderColor = if (isAiSuggested) {
                                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)
                                    } else {
                                        MaterialTheme.colorScheme.outlineVariant
                                    }
                                ),
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    OutlinedTextField(
                        value = uiState.draftInput,
                        onValueChange = onDraftChange,
                        placeholder = {
                            Text(
                                text = stringResource(
                                    if (uiState.isAiAgentOnline) {
                                        R.string.chat_input_placeholder
                                    } else {
                                        R.string.agent_staff_placeholder
                                    }
                                ),
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        singleLine = false,
                        maxLines = 3,
                        shape = RoundedCornerShape(26.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                            focusedContainerColor = MaterialTheme.colorScheme.background,
                            unfocusedContainerColor = MaterialTheme.colorScheme.background
                        ),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = { onSendDraft() }),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chat_input_field")
                    )

                    FilledIconButton(
                        onClick = onSendDraft,
                        enabled = uiState.draftInput.isNotBlank() && !uiState.isBusy,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = if (uiState.isAiAgentOnline) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.tertiary
                            },
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .size(50.dp)
                            .testTag("chat_send_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = stringResource(R.string.chat_send_cd)
                        )
                    }
                }
            }
        }
    }

    if (uiState.showAgentTasksSheet) {
        AgentTasksBottomSheet(
            tickets = uiState.agentTickets,
            onToggleTicketStatus = onToggleTicketStatus,
            onDismiss = onDismissAgentTasks
        )
    }
}

@Composable
private fun ConciergeTopHeader(
    guest: DemoGuestPersona,
    activeTone: com.example.data.ConversationalTone,
    onOpenGuestProfile: () -> Unit,
    onOpenShowcase: () -> Unit,
    onResetDemo: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.RoomService,
                            contentDescription = stringResource(R.string.cd_concierge_emblem),
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = stringResource(R.string.hotel_brand_name),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = stringResource(R.string.hotel_brand_subtitle),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onOpenShowcase,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("header_showcase_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Slideshow,
                            contentDescription = "Open client demonstration scenarios",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = onResetDemo,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("chat_reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Refresh,
                            contentDescription = stringResource(R.string.chat_reset_cd),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            ActiveGuestContextChip(
                guest = guest,
                activeTone = activeTone,
                onClick = onOpenGuestProfile,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun PresenterWalkthroughBanner(
    scenario: ShowcaseScenario,
    totalSteps: Int,
    isBusy: Boolean,
    onNextScenario: () -> Unit,
    onExit: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("presenter_mode_banner")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "${stringResource(R.string.chat_presenter_mode_label)} • ${scenario.stepNumber}/$totalSteps: ${scenario.capabilityTag}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                IconButton(
                    onClick = onExit,
                    modifier = Modifier
                        .size(36.dp)
                        .testTag("exit_presenter_mode_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(R.string.chat_exit_demo_cd),
                        tint = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Text(
                text = scenario.businessValue,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.92f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = onNextScenario,
                    enabled = !isBusy,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    ),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("next_demo_scenario_button")
                ) {
                    Text(
                        text = stringResource(R.string.chat_next_scenario),
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HotelConciergeHeroStrip(
    guest: DemoGuestPersona,
    onOpenGuestProfile: () -> Unit
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = MaterialTheme.shapes.large
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(142.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hotel_hero_1795965361032),
                contentDescription = stringResource(R.string.cd_hotel_hero),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.15f),
                                Color.Black.copy(alpha = 0.72f)
                            )
                        )
                    )
            )
            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.92f)
                ) {
                    Text(
                        text = "${stringResource(R.string.chat_demo_badge)} • ${guest.loyaltyTier.uppercase()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${guest.roomNumber} • ${guest.suiteName}",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${guest.checkInDate} – ${guest.checkOutDate} • ${guest.partySize} • Ref ${guest.confirmationCode}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.88f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    TextButton(
                        onClick = onOpenGuestProfile,
                        colors = ButtonDefaults.textButtonColors(contentColor = Color.White),
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Text(
                            text = "Profile",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatMessageBubble(
    message: ChatMessage,
    guestInitials: String,
    roomNumber: String,
    linkedTicket: AgentActionTicket?,
    onToggleTicketStatus: (String) -> Unit
) {
    val isGuest = message.sender == MessageSender.GUEST

    Row(
        horizontalArrangement = if (isGuest) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Top,
        modifier = Modifier.fillMaxWidth()
    ) {
        if (!isGuest) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .padding(top = 4.dp)
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(
                        if (message.isStaffMessage) {
                            MaterialTheme.colorScheme.tertiaryContainer
                        } else {
                            MaterialTheme.colorScheme.primaryContainer
                        }
                    )
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f),
                        shape = CircleShape
                    )
            ) {
                Icon(
                    imageVector = if (message.isStaffMessage) Icons.Filled.SupportAgent else Icons.Filled.RoomService,
                    contentDescription = null,
                    tint = if (message.isStaffMessage) {
                        MaterialTheme.colorScheme.tertiary
                    } else {
                        MaterialTheme.colorScheme.primary
                    },
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Column(
            horizontalAlignment = if (isGuest) Alignment.End else Alignment.Start,
            modifier = Modifier.widthIn(max = 330.dp)
        ) {
            if (message.scenarioTag != null && isGuest) {
                Text(
                    text = "DEMO PROMPT • ${message.scenarioTag}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(bottom = 4.dp, end = 4.dp)
                )
            }

            if (!isGuest && !message.agentStepLabel.isNullOrBlank()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.padding(bottom = 4.dp, start = 4.dp)
                ) {
                    Icon(
                        imageVector = if (message.isStaffMessage) Icons.Filled.SupportAgent else Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = message.agentStepLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(
                    topStart = if (isGuest) 20.dp else 6.dp,
                    topEnd = if (isGuest) 6.dp else 20.dp,
                    bottomStart = 20.dp,
                    bottomEnd = 20.dp
                ),
                color = if (isGuest) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surface
                },
                tonalElevation = if (isGuest) 0.dp else 2.dp,
                modifier = Modifier.then(
                    if (!isGuest) {
                        Modifier.border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(
                                topStart = 6.dp,
                                topEnd = 20.dp,
                                bottomStart = 20.dp,
                                bottomEnd = 20.dp
                            )
                        )
                    } else {
                        Modifier
                    }
                )
            ) {
                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
                    if (message.text.isBlank() && message.isStreaming) {
                        AgentThinkingIndicator(roomNumber = roomNumber)
                    } else {
                        FormattedConciergeText(
                            rawText = message.text,
                            color = if (isGuest) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )
                    }
                }
            }

            if (linkedTicket != null && !isGuest) {
                Spacer(modifier = Modifier.height(8.dp))
                AgentActionTicketCard(
                    ticket = linkedTicket,
                    onToggleStatus = { onToggleTicketStatus(linkedTicket.ticketId) }
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            val senderLabel = when {
                isGuest -> guestInitials
                message.isStaffMessage -> "Front Desk"
                else -> "Aurelia AI Agent"
            }
            val metaLine = buildString {
                append(senderLabel)
                append(" • ")
                append(message.timestampLabel)
                if (message.latencyMs != null && !isGuest) {
                    val seconds = message.latencyMs / 1000.0
                    append(String.format(" • %.1fs", seconds))
                }
            }
            Text(
                text = metaLine,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }
    }
}

@Composable
private fun ConciergeErrorCard(
    message: String,
    onRetry: () -> Unit
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.errorContainer,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("chat_error_card")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(14.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.ErrorOutline,
                contentDescription = "Error",
                tint = MaterialTheme.colorScheme.error
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "AI Agent Connection Notice",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.error
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError
                ),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("chat_retry_button")
            ) {
                Text(text = stringResource(R.string.chat_retry))
            }
        }
    }
}
