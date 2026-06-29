package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model

import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class TrainingSetting {
    READ_SPEAK("READ_SPEAK", 0),
    LISTEN_SPEAK("LISTEN_SPEAK", 1),
    HIDDEN_WORDS("HIDDEN_WORDS", 2),
    HIDDEN_PHRASE("HIDDEN_PHRASE", 3),
    ACTION_MODE("ACTION_MODE", 4),
    SHUFFLE_MODE("SHUFFLE_MODE", 5)

}
