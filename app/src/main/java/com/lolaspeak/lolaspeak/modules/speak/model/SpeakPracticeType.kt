package com.lolaspeak.lolaspeak.modules.speak.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class SpeakPracticeType(
    @DrawableRes val iconRes: Int,
    @StringRes val titleRes: Int
) {
    FREE_SPEAKING(R.drawable.ic_speak_free_speaking_glassy, R.string.screen_speak_practice_ai_speaking),
    READING_CHATS(R.drawable.ic_speak_chats_glassy, R.string.screen_speak_practice_reading_chats),
    EXPERIENCES(R.drawable.ic_speak_courses_glassy, R.string.screen_speak_practice_experiences),
    PRONUNCIATION(R.drawable.ic_speak_pronunciation_glassy, R.string.screen_speak_practice_pronunciation);

    companion object {
        fun parse(value: String): SpeakPracticeType? {
            return when (value) {
                "courses" -> EXPERIENCES
                "free_speaking" -> FREE_SPEAKING
                "chats" -> READING_CHATS
                "pronunciation" -> PRONUNCIATION
                else -> null
            }
        }
    }
}
