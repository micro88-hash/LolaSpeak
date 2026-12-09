package com.lolaspeak.lolaspeak.modules.readingchats.model

enum class ChatDifficulty {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED,
    GUIDED_SPEAKING;

    companion object {
        fun parse(value: String): ChatDifficulty {
            return when (value) {
                "BEGINNER" -> BEGINNER
                "INTERMEDIATE" -> INTERMEDIATE
                "ADVANCED" -> ADVANCED
                "GUIDED_SPEAKING" -> GUIDED_SPEAKING
                else -> BEGINNER
            }
        }
    }
}
