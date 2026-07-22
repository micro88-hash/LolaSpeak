package com.lolaspeak.lolaspeak.modules.custompractice.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SpeakSearchType

enum class AiContentType(
    @StringRes val titleRes: Int,
    @DrawableRes val activeIcon: Int,
    @DrawableRes val inactiveIcon: Int,
    @DrawableRes val coverImage: Int,
    val typeForAnalytics: SpeakSearchType
) {
    AI_CHAT(
        R.string.screen_speak_search_ai_chat,
        R.drawable.ic_ai_chat_yellow,
        R.drawable.ic_ai_chat_glassy,
        0,
        SpeakSearchType.AI_SPEAKING
    ),
    PHRASES(
        R.string.screen_speak_search_accent,
        R.drawable.ic_ai_pronunciation_yellow,
        R.drawable.ic_ai_pronunciation_glassy,
        R.drawable.ai_pronunciation_cover,
        SpeakSearchType.PRONUNCIATION
    ),
    GRAMMAR_EXERCISE(
        R.string.screen_speak_search_grammar,
        R.drawable.ic_ai_grammar_yellow,
        R.drawable.ic_ai_grammar_glassy,
        R.drawable.ai_grammar_exercise_cover,
        SpeakSearchType.GRAMMAR_EXERCISE
    ),
    GRAMMAR_SPEAKING(
        R.string.screen_speak_search_grammar,
        R.drawable.ic_ai_grammar_yellow,
        R.drawable.ic_ai_grammar_glassy,
        R.drawable.ai_grammar_speaking_cover,
        SpeakSearchType.GRAMMAR_SPEAKING
    ),
    WORDS(
        R.string.screen_speak_search_words,
        R.drawable.ic_ai_words_yellow,
        R.drawable.ic_ai_words_glassy,
        R.drawable.ai_words_cover,
        SpeakSearchType.WORDS
    ),
    UNKNOWN(0, R.drawable.ic_ai_stars_gradient_48, 0, 0, SpeakSearchType.UNKNOWN);

    companion object {
        fun parse(value: String?): AiContentType {
            return when (value) {
                "AI_CHAT" -> AI_CHAT
                "PHRASES" -> PHRASES
                "GRAMMAR_EXERCISE" -> GRAMMAR_EXERCISE
                "GRAMMAR_SPEAKING" -> GRAMMAR_SPEAKING
                "WORDS" -> WORDS
                else -> UNKNOWN
            }
        }
    }
}
