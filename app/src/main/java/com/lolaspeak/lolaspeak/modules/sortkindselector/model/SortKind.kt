package com.lolaspeak.lolaspeak.modules.sortkindselector.model

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class SortKind(val str2: String, val str3: String, val i2: Int, val i3: Int) {
    CREATED_ASC("CREATED_ASC", 0, MixpanelDbKeys.KEY_CREATED_AT, "OLDEST", R.drawable.ic_sort_oldest_glassy, R.string.screen_favorites_sort_oldest),
    CREATED_DESC("CREATED_DESC", 1, "-created_at", "NEWEST", R.drawable.ic_sort_newest_glassy, R.string.screen_favorites_sort_newest),
    WORD_AZ("WORD_AZ", 2, "word__word", "A-Z SORTING", R.drawable.ic_sort_az_glassy, R.string.screen_favorites_sort_letter_asc),
    WORD_ZA("WORD_ZA", 3, "-word__word", "Z-A SORTING", R.drawable.ic_sort_za_glassy, R.string.screen_favorites_sort_letter_desc),
    PHRASE_AZ("PHRASE_AZ", 4, "phrase__text", "A-Z SORTING", R.drawable.ic_sort_az_glassy, R.string.screen_favorites_sort_letter_asc),
    PHRASE_ZA("PHRASE_ZA", 5, "-phrase__text", "Z-A SORTING", R.drawable.ic_sort_za_glassy, R.string.screen_favorites_sort_letter_desc)
    this.value = str2;
this.analyticsValue = str3;
this.iconRes = i2;
this.titleRes = i3;
}
