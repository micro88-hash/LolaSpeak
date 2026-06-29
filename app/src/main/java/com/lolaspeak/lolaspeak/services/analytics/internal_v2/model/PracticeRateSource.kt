package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class PracticeRateSource {
    JOURNEY("JOURNEY", 0),
    WORDS(JourneyWordsProgressRequest.TYPE_WORDS, 1)

}
