package com.lolaspeak.lolaspeak.modules.tips.model

import com.lolaspeak.lolaspeak.R
import kotlin.NoWhenBranchMatchedException
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class TipsPlaybackSpeed {
    SLOW("SLOW", 0, R.drawable.ic_speed_slow, R.string.playback_speed_0_75x, 0.75f),
    NORMAL("NORMAL", 1, R.drawable.ic_speed_normal, R.string.playback_speed_1x, 1.0f),
    FAST("FAST", 2, R.drawable.ic_speed_fast, R.string.playback_speed_1_25x, 1.25f)

}
