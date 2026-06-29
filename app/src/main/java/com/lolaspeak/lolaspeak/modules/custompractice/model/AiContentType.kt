package com.lolaspeak.lolaspeak.modules.custompractice.model

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SpeakSearchType
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class AiContentType(val i2: String, val i3: String, val i4: Int, val i5: Int) {
    AI_CHAT("AI_CHAT", 0, R.string.screen_speak_search_ai_chat, R.drawable.ic_ai_chat_yellow, R.drawable.ic_ai_chat_glassy, 0, SpeakSearchType.AI_SPEAKING),
    PHRASES("PHRASES", 1, R.string.screen_speak_search_accent, R.drawable.ic_ai_pronunciation_yellow, R.drawable.ic_ai_pronunciation_glassy, R.drawable.ai_pronunciation_cover, SpeakSearchType.PRONUNCIATION),
    GRAMMAR_EXERCISE("GRAMMAR_EXERCISE", 2, R.string.screen_speak_search_grammar, R.drawable.ic_ai_grammar_yellow, R.drawable.ic_ai_grammar_glassy, R.drawable.ai_grammar_exercise_cover, SpeakSearchType.GRAMMAR_EXERCISE),
    GRAMMAR_SPEAKING("GRAMMAR_SPEAKING", 3, R.string.screen_speak_search_grammar, R.drawable.ic_ai_grammar_yellow, R.drawable.ic_ai_grammar_glassy, R.drawable.ai_grammar_speaking_cover, SpeakSearchType.GRAMMAR_SPEAKING),
    WORDS(JourneyWordsProgressRequest.TYPE_WORDS, 4, R.string.screen_speak_search_words, R.drawable.ic_ai_words_yellow, R.drawable.ic_ai_words_glassy, R.drawable.ai_words_cover, SpeakSearchType.WORDS),
    UNKNOWN("UNKNOWN", 5, 0, R.drawable.ic_ai_stars_gradient_48, 0, 0, SpeakSearchType.UNKNOWN)
    this.titleRes = i2;
this.activeIcon = i3;
this.inactiveIcon = i4;
this.coverImage = i5;
this.typeForAnalytics = speakSearchType;
}
