package com.lolaspeak.lolaspeak.modules.recent.model

import com.lolaspeak.lolaspeak.R
import kotlin.NoWhenBranchMatchedException
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class RecentActivityKind {
    EPISODE("EPISODE", 0, "EPISODE"),
    TIP("TIP", 1, "TIP"),
    JOURNEY_VIDEO("JOURNEY_VIDEO", 2, "JOURNEY_VIDEO"),
    INBOX_VIDEO("INBOX_VIDEO", 3, "INBOX_VIDEO"),
    WATCH_VIDEO("WATCH_VIDEO", 4, "WATCH_VIDEO"),
    JOURNEY_PRONUNCIATION_PACK("JOURNEY_PRONUNCIATION_PACK", 5, "JOURNEY_PRONUNCIATION_PACK"),
    SPEAK_PRONUNCIATION_PACK("SPEAK_PRONUNCIATION_PACK", 6, "SPEAK_PRONUNCIATION_PACK")

}
