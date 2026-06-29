package com.lolaspeak.lolaspeak.modules.paywall.model

import java.time.temporal.ChronoUnit
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class OfferDuration {
    WEEKLY("WEEKLY", 0, 1, ChronoUnit.WEEKS),
    MONTHLY("MONTHLY", 1, 1, ChronoUnit.MONTHS),
    THREE_MONTH("THREE_MONTH", 2, 3, ChronoUnit.MONTHS),
    ANNUAL("ANNUAL", 3, 1, ChronoUnit.YEARS)

}
