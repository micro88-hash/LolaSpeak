package com.lolaspeak.lolaspeak.modules.studybuddy.model

enum class StudyBuddyVoiceOverType {
    NEW_WORDS_START,
    PROGRESS_WORDS_START,
    TRY_AGAIN,
    WELCOME_TO_SB,
    GOOD_JOB,
    FINISH_PRACTICE,
    PHRASES_START;

    companion object {
        fun parse(value: String): StudyBuddyVoiceOverType? {
            return when (value) {
                "NEW_WORDS_START" -> NEW_WORDS_START
                "PROGRESS_WORDS_START" -> PROGRESS_WORDS_START
                "TRY_AGAIN" -> TRY_AGAIN
                "WELCOME_TO_SB" -> WELCOME_TO_SB
                "GOOD_JOB" -> GOOD_JOB
                "FINISH_PRACTICE" -> FINISH_PRACTICE
                "PHRASES_START" -> PHRASES_START
                else -> null
            }
        }
    }
}
