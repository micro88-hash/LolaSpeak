package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class WordsStartSource {
    NEW("NEW", 0),
    LEARNED("LEARNED", 1),
    IN_PROGRESS("IN_PROGRESS", 2),
    FAVORITES("FAVORITES", 3),
    CUSTOM_COLLECTION("CUSTOM_COLLECTION", 4),
    TOPIC("TOPIC", 5),
    JOURNEY("JOURNEY", 6),
    GRAMMAR("GRAMMAR", 7)

}
