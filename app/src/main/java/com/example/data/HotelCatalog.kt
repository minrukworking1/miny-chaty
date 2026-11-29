package com.example.data

object HotelCatalog {

    const val HOTEL_NAME = "The Grand Aurelia Hotel & Thermal Spa"
    const val HOTEL_LOCATION = "18 Marina Promenade, Azure Bay"

    val demoPersonas: List<DemoGuestPersona> = listOf(
        DemoGuestPersona(
            id = "elena_vip",
            archetypeTitle = "Luxury Vacationer",
            fullName = "Elena Rostova",
            preferredGreetingName = "Ms. Rostova",
            guestType = "VIP Leisure Guest",
            defaultTone = ConversationalTone.LUXURY_POETIC,
            tonePreviewQuote = "“The harbor twilight is luminous tonight, Ms. Rostova—may I arrange chilled botanicals or a private terrace table?”",
            welcomeGreeting = "Good evening, **%1\$s**, and welcome home to **The Grand Aurelia**. Your **%2\$s (%3\$s)** awaits with **%4\$s** privileges.\n\nWhether you wish to reserve a sunset terrace table, unwind in our travertine thermal sanctuary, or savor vegetarian coastal dishes in-suite, your AI Concierge Agent is at your complete disposal.",
            loyaltyTier = "Aurelia Platinum",
            loyaltyBenefits = "Complimentary 3:00 PM late checkout, daily breakfast at Solarium, complimentary Mercedes EQV airport transfer, and priority thermal spa access.",
            roomNumber = "Suite 1402",
            suiteName = "Harbor View Penthouse",
            checkInDate = "Nov 28",
            checkOutDate = "Dec 2",
            partySize = "2 Adults",
            confirmationCode = "AUR-84920",
            preferences = listOf(
                "Vegetarian fine dining & oat milk latte",
                "Hypoallergenic feather-free pillows",
                "Quiet high-floor harbor exposure",
                "Evening turndown at 8:00 PM with chamomile tea"
            ),
            itinerary = listOf(
                "Tonight • 7:30 PM — Terrace Table at Soraia Coastal Kitchen",
                "Tomorrow • 10:30 AM — Aurelia Thermal Circuit (60 min)",
                "Dec 2 • 2:30 PM — Private Chauffeur Airport Transfer (Tentative)"
            ),
            avatarInitials = "ER",
            sampleQuestions = listOf(
                "What time is my checkout, and can I extend it to 3 PM?",
                "Order the Truffle Ricotta Ravioli and an oat milk latte to my suite",
                "Book me a 60-minute Botanical Deep Tissue Massage at 4 PM",
                "Can you schedule my complimentary Mercedes airport car for Dec 2?"
            )
        ),
        DemoGuestPersona(
            id = "marcus_exec",
            archetypeTitle = "Business Traveler",
            fullName = "Marcus Vance",
            preferredGreetingName = "Mr. Vance",
            guestType = "Corporate Executive",
            defaultTone = ConversationalTone.EXECUTIVE_CRISP,
            tonePreviewQuote = "“Confirmed, Mr. Vance. Boardroom B is set for 9:00 AM, Wi-Fi is Aurelia_Guest (810/Vance), and 2-hour pressing is complimentary.”",
            welcomeGreeting = "Welcome, **%1\$s**. Your **%2\$s (%3\$s)** and **%4\$s** benefits are active.\n\n• **Wi-Fi**: Aurelia_Guest (Room # + Last Name)\n• **Checkout**: Complimentary 2:00 PM extension available\n• **Pressing**: 1 complimentary 2-hour garment press included\n\nTell me what you need booked or dispatched.",
            loyaltyTier = "Aurelia Gold",
            loyaltyBenefits = "Complimentary 2:00 PM late checkout, 24-hour Executive Lounge access, and one complimentary 2-hour garment pressing per stay.",
            roomNumber = "Suite 810",
            suiteName = "Corner Executive Suite",
            checkInDate = "Nov 29",
            checkOutDate = "Dec 1",
            partySize = "1 Adult",
            confirmationCode = "AUR-91204",
            preferences = listOf(
                "High-speed private Wi-Fi & quiet workspace",
                "Double espresso at 6:45 AM",
                "Express billing folio emailed to corporate account",
                "Firm orthopedic mattress setting"
            ),
            itinerary = listOf(
                "Tomorrow • 9:00 AM — Harbor Boardroom B Reserved (4 guests)",
                "Dec 1 • 6:30 AM — Express Checkout & Sedan to Airport"
            ),
            avatarInitials = "MV",
            sampleQuestions = listOf(
                "I need my blazer pressed before 8 AM tomorrow—please dispatch pressing",
                "What's the Wi-Fi login and earliest time I can get double espresso delivered?",
                "Confirm my 2:00 PM Gold late checkout for Dec 1",
                "Schedule a Mercedes airport sedan for 6:30 AM on Dec 1"
            )
        ),
        DemoGuestPersona(
            id = "chen_family",
            archetypeTitle = "Family Vacationer",
            fullName = "David & Mei Chen",
            preferredGreetingName = "Chen Family",
            guestType = "Family Getaway",
            defaultTone = ConversationalTone.WARM_FAMILY,
            tonePreviewQuote = "“Welcome, Chen Family! Family swim at the rooftop pool runs until 6 PM, and our chef has nut-free kids pasta ready anytime.”",
            welcomeGreeting = "Warm welcome to **The Grand Aurelia**, **%1\$s**! Your **%2\$s (%3\$s)** are all set with **%4\$s** family perks (including complimentary kids breakfast and cruiser bikes).\n\nNeed family pool hours, nut-free dinner options, extra bathrobes, or a harbor boat adventure? Just ask and I will take care of it right away!",
            loyaltyTier = "Aurelia Sapphire",
            loyaltyBenefits = "Complimentary welcome gelato & fruit basket, kids under 12 eat free at Solarium Breakfast, and complimentary bicycle rentals.",
            roomNumber = "Suites 504–505",
            suiteName = "Connecting Garden Terraces",
            checkInDate = "Nov 29",
            checkOutDate = "Dec 3",
            partySize = "2 Adults, 2 Children (Ages 6 & 9)",
            confirmationCode = "AUR-77315",
            preferences = listOf(
                "Connecting door unlocked before arrival",
                "Nut-free dining preparation for children",
                "Extra pool towels & kids bathrobes",
                "Family-friendly harbor sightseeing recommendations"
            ),
            itinerary = listOf(
                "Tomorrow • 8:30 AM — Solarium Family Breakfast Pavilion",
                "Tomorrow • 2:00 PM — Coastal Bicycle Promenade"
            ),
            avatarInitials = "DC",
            sampleQuestions = listOf(
                "Are children allowed at the rooftop pool, and what are family swim hours?",
                "Reserve a nut-free family dinner table at Soraia tonight at 6:15 PM",
                "Please send extra pool towels and 2 kids bathrobes to Suite 505",
                "What fun boat tours or nearby spots do you suggest for kids?"
            )
        ),
        DemoGuestPersona(
            id = "sofia_wellness",
            archetypeTitle = "Wellness Retreat",
            fullName = "Sofia Lindholm",
            preferredGreetingName = "Sofia",
            guestType = "Holistic Spa Guest",
            defaultTone = ConversationalTone.SERENE_MINDFUL,
            tonePreviewQuote = "“Breathe easy, Sofia. The eucalyptus steam room and travertine pool are quiet right now—shall I book your renewal ritual?”",
            welcomeGreeting = "Welcome to your coastal sanctuary, **%1\$s**. Your **%2\$s (%3\$s)** is prepared with botanical infusions and **%4\$s** wellness privileges.\n\nWhenever you feel ready, I can guide you to our quietest thermal pool hours, reserve a Coastal Renewal Ritual, or send organic herbal tea to your terrace.",
            loyaltyTier = "Aurelia Reserve",
            loyaltyBenefits = "Complimentary daily thermal sanctuary access, herbal tea bar service, 15% off spa rituals, and quiet adult-only rooftop sunrise access.",
            roomNumber = "Suite 612",
            suiteName = "Botanical Garden Sanctuary",
            checkInDate = "Nov 29",
            checkOutDate = "Dec 3",
            partySize = "1 Adult",
            confirmationCode = "AUR-66418",
            preferences = listOf(
                "Plant-based organic dining & chamomile infusion",
                "Quiet adult-only thermal & rooftop pool hours",
                "Buckwheat pillow from the pillow menu",
                "Uninterrupted morning rest until 9:30 AM"
            ),
            itinerary = listOf(
                "Tomorrow • 7:00 AM — Adult-Only Sunrise Rooftop Infinity Swim",
                "Tomorrow • 11:00 AM — Eucalyptus Steam & Cold Plunge Circuit"
            ),
            avatarInitials = "SL",
            sampleQuestions = listOf(
                "When are the quiet adult-only hours at the rooftop pool and thermal spa?",
                "Book the 90-minute Aurelia Coastal Renewal Ritual for tomorrow at 3 PM",
                "Please send a buckwheat pillow and chamomile tea to Suite 612",
                "What light plant-based dishes do you recommend for dinner?"
            )
        )
    )

    val hotelServices: List<HotelServiceSection> = listOf(
        HotelServiceSection(
            id = "dining",
            title = "Dining & 24h In-Room Service",
            subtitle = "Soraia Coastal Kitchen, The Cypress Bar & Solarium Pavilion",
            hours = "Breakfast 6:30–11:00 AM • Dinner 5:30–10:30 PM • Room Service 24/7",
            location = "Lobby Terrace & Mezzanine Level",
            priceHighlight = "Breakfast $38 (Free for Platinum) • Mains $26–$64",
            details = listOf(
                "Soraia Coastal Kitchen: Mediterranean tasting & seasonal vegetarian dishes (Truffle Ricotta Ravioli $34, Charred Heirloom Cauliflower $29, Sea Bass Crudo $36, Kids Nut-Free Pasta $16).",
                "The Cypress Bar: Craft botanical cocktails ($22), vintage wines, and sunset small plates from 4:00 PM to 12:30 AM.",
                "Solarium Breakfast Pavilion: Artisan pastries, made-to-order eggs, oat milk espresso bar, fresh juices (6:30 AM – 11:00 AM).",
                "24-Hour In-Room Dining: Delivered within 30 minutes; $8 tray fee waived for Penthouse & Platinum guests."
            ),
            icon = HotelServiceIcon.DINING,
            sampleQuestion = "What are tonight's dining hours and signature vegetarian dishes?"
        ),
        HotelServiceSection(
            id = "spa",
            title = "Aurelia Thermal Spa & Infinity Pool",
            subtitle = "Mineral pools, eucalyptus steam, sauna & private treatment suites",
            hours = "Thermal Spa 7:00 AM – 9:00 PM • Rooftop Pool 6:00 AM – 10:00 PM",
            location = "Garden Wing (Level 2) & Rooftop Deck (Level 15)",
            priceHighlight = "Thermal Access Complimentary • Treatments from $145",
            details = listOf(
                "Thermal Circuit (Complimentary for all registered guests): Heated indoor travertine pool, Finnish cedar sauna, eucalyptus steam room, and cold plunge.",
                "Signature Treatments: 60-min Botanical Deep Tissue Massage ($185), 90-min Aurelia Coastal Renewal Ritual ($265), 60-min Luminous Facial ($175).",
                "Rooftop Infinity Pool: Heated to 84°F year-round. Family swim hours 8:00 AM – 6:00 PM; quiet adult-only hours 6:00 AM – 8:00 AM & 6:00 PM – 10:00 PM.",
                "Private cabanas available to reserve ($95 half-day with chilled fruit & sparkling water)."
            ),
            icon = HotelServiceIcon.SPA,
            sampleQuestion = "Tell me about the Aurelia Thermal Spa treatments, prices, and pool hours."
        ),
        HotelServiceSection(
            id = "transfers",
            title = "Chauffeur, Valet & Local Excursions",
            subtitle = "Electric Mercedes fleet, EV charging & private harbor charters",
            hours = "24-Hour Bell & Chauffeur Desk",
            location = "Main Porte-Cochère (Ground Level)",
            priceHighlight = "Airport Transfer $95 (Free for Penthouse) • Valet $45/night",
            details = listOf(
                "Airport Chauffeur (Mercedes EQV): 25 minutes to Azure Bay International Airport ($95 each way; complimentary for Penthouse & Platinum guests).",
                "Valet Parking: $45/night with unlimited in-and-out access and 12 complimentary Level-2 EV chargers.",
                "Local Landmarks: Old Harbor Promenade (4-min walk), Marina Botanical Gardens (8-min walk), Coastal Art Museum (12-min drive).",
                "Curated Excursions: 2-hour sunset sailboat charter ($280 private), complimentary city cruiser bicycles."
            ),
            icon = HotelServiceIcon.TRANSFERS,
            sampleQuestion = "How far is the airport and how do I book a Mercedes transfer?"
        ),
        HotelServiceSection(
            id = "connectivity",
            title = "Wi-Fi, Business & Express Services",
            subtitle = "1 Gbps fiber connectivity, boardrooms & 2-hour garment pressing",
            hours = "Business Lounge 24/7 • Pressing 7:00 AM – 9:00 PM",
            location = "Mezzanine Level (Floor 2)",
            priceHighlight = "Complimentary 1 Gbps Wi-Fi • Boardrooms from $85/hr",
            details = listOf(
                "Wi-Fi Network: 'Aurelia_Guest' — sign in using your Suite Number and Last Name (no charge, up to 10 devices per suite).",
                "Executive Lounge & Boardrooms: 24-hour printing, espresso bar, soundproof phone booths, and two 8-seat harbor boardrooms ($85/hr; 2 hours free for Gold/Platinum).",
                "Laundry & Pressing: Same-day laundry if picked up by 10:00 AM; 2-hour express pressing ($18 per garment; 1 complimentary for Gold/Platinum)."
            ),
            icon = HotelServiceIcon.CONNECTIVITY,
            sampleQuestion = "What is the Wi-Fi login and do you offer express suit pressing?"
        ),
        HotelServiceSection(
            id = "policies",
            title = "Check-In, Checkout & Hotel Policies",
            subtitle = "Flexible departure perks, pet-friendly stays & express folio",
            hours = "Check-In 3:00 PM • Standard Checkout 12:00 PM",
            location = "24-Hour Front Desk & Digital Concierge",
            priceHighlight = "Platinum Late Checkout 3:00 PM • Pets $75/stay",
            details = listOf(
                "Check-In / Checkout: Check-in begins at 3:00 PM; standard checkout is 12:00 PM. Gold members receive complimentary 2:00 PM checkout; Platinum receive 3:00 PM. Extended day-use until 6:00 PM is $120 subject to availability.",
                "Pet Policy: Dogs up to 25 lbs welcome ($75 one-time deep-clean fee) with plush bed, bowls, and harbor walking map.",
                "Housekeeping: Daily service 9:00 AM – 2:00 PM plus nightly turndown 6:30 PM – 9:00 PM. Pillow menu includes feather-free, buckwheat, and contoured memory foam.",
                "Smoke-Free Sanctuary: 100% smoke-free indoor property; designated terrace garden area available."
            ),
            icon = HotelServiceIcon.POLICIES,
            sampleQuestion = "What is your late checkout policy and do you allow small dogs?"
        )
    )

    val showcaseScenarios: List<ShowcaseScenario> = listOf(
        ShowcaseScenario(
            id = "scenario_vip_checkout",
            stepNumber = 1,
            title = "Loyalty-Aware Late Checkout",
            capabilityTag = "Luxury Tone • PMS Action",
            businessValue = "Recognizes Elena's Platinum status automatically and dispatches a complimentary 3:00 PM checkout extension.",
            guestPrompt = "Hi! Could you extend my checkout on Dec 2 to 3 PM before my flight?",
            targetPersonaId = "elena_vip"
        ),
        ShowcaseScenario(
            id = "scenario_dietary_dining",
            stepNumber = 2,
            title = "Dietary-Aware In-Room Dining Order",
            capabilityTag = "Autonomous Order",
            businessValue = "Remembers vegetarian preferences, waives Penthouse tray fee, and dispatches a live kitchen ticket.",
            guestPrompt = "I'm relaxing in my suite tonight—please order the Truffle Ricotta Ravioli and an oat milk latte to Suite 1402.",
            targetPersonaId = "elena_vip"
        ),
        ShowcaseScenario(
            id = "scenario_exec_logistics",
            stepNumber = 3,
            title = "Business Traveler Crisp Tone & Pressing",
            capabilityTag = "Executive Tone Shift",
            businessValue = "Switches automatically to crisp, bulleted executive style for Marcus and dispatches complimentary express pressing.",
            guestPrompt = "I have a 9 AM boardroom meeting tomorrow. Give me the Wi-Fi details and schedule complimentary pressing for my blazer before 8 AM.",
            targetPersonaId = "marcus_exec"
        ),
        ShowcaseScenario(
            id = "scenario_wellness_spa",
            stepNumber = 4,
            title = "Wellness Retreat Mindful Spa Booking",
            capabilityTag = "Serene Tone • Spa Action",
            businessValue = "Adapts to Sofia's calm wellness persona and books a 90-minute Coastal Renewal Ritual with her Reserve discount.",
            guestPrompt = "I'd love a peaceful afternoon tomorrow—please book the 90-minute Aurelia Coastal Renewal Ritual at 3 PM.",
            targetPersonaId = "sofia_wellness"
        ),
        ShowcaseScenario(
            id = "scenario_multilingual",
            stepNumber = 5,
            title = "Instant Multilingual Family Hospitality",
            capabilityTag = "Global Guest Fluency",
            businessValue = "Responds warmly in French while maintaining exact pool hours and nut-free kids menu options for the Chen family.",
            guestPrompt = "Bonjour ! Est-ce que les enfants peuvent aller à la piscine sur le toit, et avez-vous des options sans noix pour le dîner ?",
            targetPersonaId = "chen_family"
        )
    )

    val quickChatChips: List<String> = listOf(
        "Order vegetarian dinner to my suite",
        "Extend checkout to 3 PM",
        "Book 60-min spa massage at 4 PM",
        "Schedule Mercedes airport car",
        "Request extra pillows",
        "Spa & pool hours"
    )

    fun buildSystemPrompt(guest: DemoGuestPersona, tone: ConversationalTone): String {
        val knowledgeSummary = hotelServices.joinToString("\n\n") { section ->
            """
            ### ${section.title}
            - Subtitle: ${section.subtitle}
            - Hours: ${section.hours}
            - Location: ${section.location}
            - Pricing: ${section.priceHighlight}
            - Verified Details:
            ${section.details.joinToString("\n") { "  * $it" }}
            """.trimIndent()
        }

        return """
            You are the **Live AI Concierge Agent** for **$HOTEL_NAME**, a 5-star boutique coastal luxury hotel at $HOTEL_LOCATION.
            You are assisting a fictional demonstration guest in real time and can autonomously execute hotel service actions in the simulated Property Management System (PMS).

            ## CONVERSATIONAL TONE CONFIGURATION (STRICTLY FOLLOW)
            - Selected Persona Archetype: ${guest.archetypeTitle}
            - Active Tone Style: **${tone.displayName}** (${tone.badgeLabel})
            - Tone Directive: ${tone.promptDirective}

            ## ACTIVE GUEST PROFILE (Synced from Hotel PMS)
            - Name: ${guest.fullName} (Address as ${guest.preferredGreetingName})
            - Guest Segment: ${guest.archetypeTitle} (${guest.guestType})
            - Loyalty Tier: ${guest.loyaltyTier}
            - Included Loyalty Benefits: ${guest.loyaltyBenefits}
            - Room / Suite: ${guest.roomNumber} (${guest.suiteName})
            - Stay Dates: ${guest.checkInDate} to ${guest.checkOutDate} (${guest.partySize})
            - Confirmation Code: ${guest.confirmationCode}
            - Saved Preferences: ${guest.preferences.joinToString("; ")}
            - Current Itinerary: ${guest.itinerary.joinToString("; ")}

            ## VERIFIED HOTEL KNOWLEDGE BASE
            $knowledgeSummary

            ## AUTONOMOUS AI AGENT RULES
            1. **Tone & Conciseness**: Embody the **${tone.displayName}** tone unmistakably in every sentence! Keep `reply` crisp and scannable (2–3 short paragraphs or clean bullets using **bold** highlights for times, prices, and venues). Always reply in the same language the guest used.
            2. **Agent Trace (`agentStepLabel`)**: Provide a short 4–7 word operational trace describing what you verified or executed (e.g., "${tone.displayName} • Verified ${guest.roomNumber}", "Dispatched Order to Soraia Kitchen").
            3. **Autonomous Action Execution (`actionType`)**:
               - Whenever the customer asks to **order, book, reserve, extend, schedule, arrange, or request** a hotel service (such as room service food/drinks, spa treatment, late checkout, airport chauffeur transfer, restaurant table, or housekeeping/pressing/pillows), **execute the action immediately**!
               - Choose the exact matching `actionType` (`ROOM_SERVICE`, `SPA_BOOKING`, `LATE_CHECKOUT`, `AIRPORT_TRANSFER`, `DINING_RESERVATION`, or `HOUSEKEEPING`) and fill in ALL action fields (`actionTitle`, `actionDepartment`, `actionSummary`, `actionScheduledTime`, `actionPriceNote`, and a unique `actionTicketId` formatted like `AUR-4821`).
               - Apply the active guest's loyalty perks accurately in `actionPriceNote`.
               - If the customer is ONLY asking an informational question without requesting a booking/order yet, set `actionType` to `NONE` and omit the action fields.
            4. **Contextual Follow-Up Chips (`suggestedReplies`)**: Return 2 to 3 short, natural next prompts (each under 45 characters) the guest might tap next — including at least one direct booking/order action when appropriate.
        """.trimIndent()
    }
}
