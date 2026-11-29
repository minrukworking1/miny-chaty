package com.example.data

enum class AppDestination {
    GUEST_DEMO,
    CONCIERGE,
    SHOWCASE
}

enum class MessageSender {
    GUEST,
    CONCIERGE
}

enum class HotelServiceIcon {
    DINING,
    SPA,
    TRANSFERS,
    CONNECTIVITY,
    POLICIES
}

enum class AgentActionType {
    ROOM_SERVICE,
    SPA_BOOKING,
    LATE_CHECKOUT,
    AIRPORT_TRANSFER,
    DINING_RESERVATION,
    HOUSEKEEPING,
    NONE
}

enum class AgentTaskStatus {
    CONFIRMED,
    CANCELLED
}

enum class ConversationalTone(
    val displayName: String,
    val badgeLabel: String,
    val description: String,
    val promptDirective: String
) {
    LUXURY_POETIC(
        displayName = "Indulgent Luxury",
        badgeLabel = "Unhurried & Refined",
        description = "Poetic, sensory 5-star hospitality that highlights bespoke experiences and private upgrades.",
        promptDirective = "Speak in an unhurried, refined, poetic 5-star boutique luxury tone. Evoke calm coastal elegance and sensory detail (sunset harbor views, artisanal pairings, private sanctuary), and graciously highlight complimentary VIP privileges."
    ),
    EXECUTIVE_CRISP(
        displayName = "Crisp Executive",
        badgeLabel = "Direct & Efficient",
        description = "Concise, structured answers leading with exact times, logistics, Wi-Fi info, and instant confirmations.",
        promptDirective = "Speak in a sharp, crisp, high-efficiency executive assistant tone. Lead immediately with key facts, times, prices, and confirmations in tight bullet points. Respect the guest's time—zero fluff or flowery filler."
    ),
    WARM_FAMILY(
        displayName = "Warm & Upbeat",
        badgeLabel = "Friendly & Practical",
        description = "Cheerful, reassuring hospitality tailored for families—emphasizing safety, fun, and convenience.",
        promptDirective = "Speak in a genuinely warm, upbeat, and practical family-friendly tone. Be reassuring about dietary safety (like nut-free dining), highlight kid-friendly hours and activities, and keep everything effortless and joyful."
    ),
    SERENE_MINDFUL(
        displayName = "Serene Wellness",
        badgeLabel = "Calm & Restorative",
        description = "Gentle, unhurried cadence centered on holistic balance, spa rituals, and restful sleep.",
        promptDirective = "Speak in a soothing, mindful, restorative wellness concierge tone. Use calm, unhurried language emphasizing tranquility, thermal rituals, botanical infusions, quiet pool hours, and restorative comfort."
    )
}

data class AgentActionTicket(
    val ticketId: String,
    val type: AgentActionType,
    val title: String,
    val department: String,
    val summary: String,
    val scheduledTime: String,
    val priceNote: String,
    val guestName: String,
    val roomNumber: String,
    val createdAt: String,
    val status: AgentTaskStatus = AgentTaskStatus.CONFIRMED
)

data class AgentTurnResult(
    val reply: String,
    val agentStepLabel: String,
    val suggestedReplies: List<String>,
    val actionTicket: AgentActionTicket?
)

data class DemoGuestPersona(
    val id: String,
    val archetypeTitle: String,
    val fullName: String,
    val preferredGreetingName: String,
    val guestType: String,
    val defaultTone: ConversationalTone,
    val tonePreviewQuote: String,
    val welcomeGreeting: String,
    val loyaltyTier: String,
    val loyaltyBenefits: String,
    val roomNumber: String,
    val suiteName: String,
    val checkInDate: String,
    val checkOutDate: String,
    val partySize: String,
    val confirmationCode: String,
    val preferences: List<String>,
    val itinerary: List<String>,
    val avatarInitials: String,
    val sampleQuestions: List<String>
)

data class HotelServiceSection(
    val id: String,
    val title: String,
    val subtitle: String,
    val hours: String,
    val location: String,
    val priceHighlight: String,
    val details: List<String>,
    val icon: HotelServiceIcon,
    val sampleQuestion: String
)

data class ShowcaseScenario(
    val id: String,
    val stepNumber: Int,
    val title: String,
    val capabilityTag: String,
    val businessValue: String,
    val guestPrompt: String,
    val targetPersonaId: String
)

data class ChatMessage(
    val id: String,
    val sender: MessageSender,
    val text: String,
    val timestampLabel: String,
    val isStreaming: Boolean = false,
    val isError: Boolean = false,
    val latencyMs: Long? = null,
    val scenarioTag: String? = null,
    val agentStepLabel: String? = null,
    val actionTicketId: String? = null,
    val isStaffMessage: Boolean = false
)

sealed interface InferenceState {
    data object Idle : InferenceState
    data object Loading : InferenceState
    data object Streaming : InferenceState
    data class Error(val message: String, val failedPrompt: String) : InferenceState
}
