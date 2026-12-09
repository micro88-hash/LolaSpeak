package com.lolaspeak.lolaspeak.modules.chatpractice.model

enum class ChatPhraseContentType {
    SPEECH_RECOGNITION,
    PRONUNCIATION,
    LINKING,
    INTONATION,
    WATCH_VIDEO,
    TEXT,
    PICTURE,
    VIDEO_LOOP,
    FREE_SPEAKING,
    GOALS_ACHIEVED,
    UNDEFINED
    ;

    companion object {
        fun parse(value: String?): ChatPhraseContentType {
            return when (value) {
                "SPEECH_RECOGNITION" -> SPEECH_RECOGNITION
                "PRONUNCIATION" -> PRONUNCIATION
                "LINKING" -> LINKING
                "INTONATION" -> INTONATION
                "WATCH_VIDEO" -> WATCH_VIDEO
                "TEXT" -> TEXT
                "PICTURE" -> PICTURE
                "VIDEO_LOOP" -> VIDEO_LOOP
                else -> UNDEFINED
            }
        }
    }
}
