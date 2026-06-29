package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class StudyBuddyTaskKind {
    WORDS(JourneyWordsProgressRequest.TYPE_WORDS, 0),
    PHRASES("PHRASES", 1)

}
