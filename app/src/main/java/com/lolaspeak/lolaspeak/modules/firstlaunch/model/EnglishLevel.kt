package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

/**
 * The levels of "What's your English level?" (first page of FirstLaunchActivity).
 *
 * [ZERO] ("Starting from Zero") only exists in the questionnaire: the rest of the app (journeys, chats, words)
 * has content for BEGINNER / INTERMEDIATE / ADVANCED, so it sees ZERO as BEGINNER ([appLevel]). The questionnaire
 * answer itself is kept as ZERO (DB table user_preferences).
 */
enum class EnglishLevel(
    @DrawableRes val imageResource: Int,
    @StringRes val titleResource: Int,
    @StringRes val subtitleResource: Int
) {
    ZERO(R.drawable.zero, R.string.english_level_zero, R.string.english_level_zero_subtitle),
    BEGINNER(R.drawable.beginner, R.string.english_level_beginner, R.string.english_level_beginner_subtitle),
    INTERMEDIATE(R.drawable.intermediate, R.string.english_level_intermediate, R.string.english_level_intermediate_subtitle),
    ADVANCED(R.drawable.advanced, R.string.english_level_advanced, R.string.english_level_advanced_subtitle);

    /** The level the rest of the app works with (ZERO -> BEGINNER). */
    val appLevel: EnglishLevel get() = if (this == ZERO) BEGINNER else this

    companion object {
        /** BEGINNER / INTERMEDIATE / ADVANCED name of a level as stored for the app ("ZERO" -> "BEGINNER"). */
        fun appLevelName(value: String): String = if (value == ZERO.name) BEGINNER.name else value

        fun parse(value: String?): EnglishLevel = when (value) {
            "ZERO" -> ZERO
            "INTERMEDIATE" -> INTERMEDIATE
            "ADVANCED" -> ADVANCED
            "BEGINNER" -> BEGINNER
            else -> INTERMEDIATE
        }
    }
}
