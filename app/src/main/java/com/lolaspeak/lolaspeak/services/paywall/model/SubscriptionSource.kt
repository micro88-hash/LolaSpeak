package com.lolaspeak.lolaspeak.services.paywall.model

import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class SubscriptionSource {
    REVENUECAT("REVENUECAT", 0),
    STRIPE("STRIPE", 1),
    FAMILY_ATTACHMENT("FAMILY_ATTACHMENT", 2),
    PROMO("PROMO", 3),
    UNDEFINED("UNDEFINED", 4)

}
