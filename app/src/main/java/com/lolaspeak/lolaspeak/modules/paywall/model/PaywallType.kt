package com.lolaspeak.lolaspeak.modules.paywall.model

import kotlin.NoWhenBranchMatchedException
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class PaywallType {
    FREE_TRIAL("FREE_TRIAL", 0),
    SPECIAL_OFFER("SPECIAL_OFFER", 1),
    BEST_OFFER("BEST_OFFER", 2),
    WINBACK_OFFER("WINBACK_OFFER", 3),
    NONE("NONE", 4)

}
