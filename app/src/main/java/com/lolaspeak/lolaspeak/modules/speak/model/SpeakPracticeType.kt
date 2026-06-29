package com.lolaspeak.lolaspeak.modules.speak.model

import com.lolaspeak.lolaspeak.R
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class SpeakPracticeType {
    FREE_SPEAKING("FREE_SPEAKING", 0, R.drawable.ic_speak_free_speaking_glassy, R.string.screen_speak_practice_ai_speaking),
    READING_CHATS("READING_CHATS", 1, R.drawable.ic_speak_chats_glassy, R.string.screen_speak_practice_reading_chats),
    EXPERIENCES("EXPERIENCES", 2, R.drawable.ic_speak_courses_glassy, R.string.screen_speak_practice_experiences),
    PRONUNCIATION("PRONUNCIATION", 3, R.drawable.ic_speak_pronunciation_glassy, R.string.screen_speak_practice_pronunciation)

}
