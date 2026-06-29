package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model

import com.facebook.share.internal.ShareConstants
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class EpisodeMode {
    PRACTICE("PRACTICE", 0),
    ACTION(ShareConstants.ACTION, 1),
    UNKNOWN("UNKNOWN", 2)

}
