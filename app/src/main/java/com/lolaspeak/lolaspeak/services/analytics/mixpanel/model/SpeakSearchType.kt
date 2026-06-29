package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class SpeakSearchType {
    AI_SPEAKING("AI_SPEAKING", 0),
    PRONUNCIATION("PRONUNCIATION", 1),
    GRAMMAR_SPEAKING("GRAMMAR_SPEAKING", 2),
    GRAMMAR_EXERCISE("GRAMMAR_EXERCISE", 3),
    WORDS(JourneyWordsProgressRequest.TYPE_WORDS, 4),
    UNKNOWN("UNKNOWN", 5)

}
