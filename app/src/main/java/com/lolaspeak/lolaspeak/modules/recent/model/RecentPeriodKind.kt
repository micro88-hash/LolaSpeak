package com.lolaspeak.lolaspeak.modules.recent.model

import com.lolaspeak.lolaspeak.R
import kotlin.NoWhenBranchMatchedException
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class RecentPeriodKind {
    TODAY("TODAY", 0, "TODAY"),
    YESTERDAY("YESTERDAY", 1, "YESTERDAY"),
    EARLIER("EARLIER", 2, "EARLIER")

}
