package com.lolaspeak.lolaspeak.networking.model.grammar

import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class GrammarExerciseState {
    CURRENT("CURRENT", 0),
    LOCKED("LOCKED", 1),
    COMPLETED("COMPLETED", 2),
    AVAILABLE("AVAILABLE", 3)

}
