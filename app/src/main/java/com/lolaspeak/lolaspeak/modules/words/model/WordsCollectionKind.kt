package com.lolaspeak.lolaspeak.modules.words.model

import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class WordsCollectionKind {
    COMPLETED("COMPLETED", 0),
    IN_PROGRESS("IN_PROGRESS", 1),
    PACKS("PACKS", 2),
    FAVORITES("FAVORITES", 3),
    USER_PACKS("USER_PACKS", 4),
    DEFAULT("DEFAULT", 5)

}
