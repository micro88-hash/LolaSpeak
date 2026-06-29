package com.lolaspeak.lolaspeak.modules.chatpractice.model

import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class ChatPhraseContentType {
    SPEECH_RECOGNITION("SPEECH_RECOGNITION", 0),
    PRONUNCIATION("PRONUNCIATION", 1),
    LINKING("LINKING", 2),
    INTONATION("INTONATION", 3),
    WATCH_VIDEO("WATCH_VIDEO", 4),
    TEXT("TEXT", 5),
    PICTURE("PICTURE", 6),
    VIDEO_LOOP("VIDEO_LOOP", 7),
    FREE_SPEAKING("FREE_SPEAKING", 8),
    GOALS_ACHIEVED("GOALS_ACHIEVED", 9),
    UNDEFINED("UNDEFINED", 10)

}
