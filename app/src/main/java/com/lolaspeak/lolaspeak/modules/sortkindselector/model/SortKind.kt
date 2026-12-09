package com.lolaspeak.lolaspeak.modules.sortkindselector.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class SortKind(
    val value: String,
    val analyticsValue: String,
    @DrawableRes val iconRes: Int,
    @StringRes val titleRes: Int
) {
    CREATED_ASC("created_at", "OLDEST", R.drawable.ic_sort_oldest_glassy, R.string.screen_favorites_sort_oldest),
    CREATED_DESC("-created_at", "NEWEST", R.drawable.ic_sort_newest_glassy, R.string.screen_favorites_sort_newest),
    WORD_AZ("word__word", "A-Z SORTING", R.drawable.ic_sort_az_glassy, R.string.screen_favorites_sort_letter_asc),
    WORD_ZA("-word__word", "Z-A SORTING", R.drawable.ic_sort_za_glassy, R.string.screen_favorites_sort_letter_desc),
    PHRASE_AZ("phrase__text", "A-Z SORTING", R.drawable.ic_sort_az_glassy, R.string.screen_favorites_sort_letter_asc),
    PHRASE_ZA("-phrase__text", "Z-A SORTING", R.drawable.ic_sort_za_glassy, R.string.screen_favorites_sort_letter_desc)
}
