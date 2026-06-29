package com.lolaspeak.lolaspeak.modules.main.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class TabItemState {
    JOURNEY("JOURNEY", 0),
    SPEAK("SPEAK", 1),
    WORDS(JourneyWordsProgressRequest.TYPE_WORDS, 2),
    GRAMMAR("GRAMMAR", 3),
    WATCH("WATCH", 4)

}
