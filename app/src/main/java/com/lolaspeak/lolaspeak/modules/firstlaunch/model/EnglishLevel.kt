package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class EnglishLevel(
    @DrawableRes val imageResource: Int,
    @StringRes val titleResource: Int,
    @StringRes val subtitleResource: Int
) {
    BEGINNER(R.drawable.beginner, R.string.english_level_beginner, R.string.english_level_beginner_subtitle),
    INTERMEDIATE(R.drawable.intermediate, R.string.english_level_intermediate, R.string.english_level_intermediate_subtitle),
    ADVANCED(R.drawable.advanced, R.string.english_level_advanced, R.string.english_level_advanced_subtitle);

    companion object {
        fun parse(value: String?): EnglishLevel = when (value) {
            "INTERMEDIATE" -> INTERMEDIATE
            "ADVANCED" -> ADVANCED
            "BEGINNER" -> BEGINNER
            else -> INTERMEDIATE
        }
    }
}
