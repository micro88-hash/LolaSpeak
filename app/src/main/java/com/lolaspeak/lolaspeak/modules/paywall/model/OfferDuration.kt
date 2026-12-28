package com.lolaspeak.lolaspeak.modules.paywall.model

import java.time.temporal.ChronoUnit

enum class OfferDuration(val duration: Int, val unit: ChronoUnit) {
    WEEKLY(1, ChronoUnit.WEEKS),
    MONTHLY(1, ChronoUnit.MONTHS),
    THREE_MONTH(3, ChronoUnit.MONTHS),
    ANNUAL(1, ChronoUnit.YEARS)
}
