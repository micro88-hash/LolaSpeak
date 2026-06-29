package com.lolaspeak.lolaspeak.modules.pronunciation.model

import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class PronunciationState {
    INITIAL("INITIAL", 0),
    STOPPED("STOPPED", 1),
    RECORDING("RECORDING", 2),
    RECOGNITION("RECOGNITION", 3)

}
