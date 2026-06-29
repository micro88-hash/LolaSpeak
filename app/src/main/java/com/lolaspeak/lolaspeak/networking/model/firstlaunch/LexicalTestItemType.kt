package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class LexicalTestItemType {
    LEX_WORD_BY_IMAGE("LEX_WORD_BY_IMAGE", 0),
    LEX_COMBINE_WORDS_BY_IMAGES("LEX_COMBINE_WORDS_BY_IMAGES", 1),
    LEX_WORD_BY_IMAGE_TEXT("LEX_WORD_BY_IMAGE_TEXT", 2),
    LEX_COMBINE_IMAGES_BY_WORD("LEX_COMBINE_IMAGES_BY_WORD", 3),
    LEX_POS_NEG("LEX_POS_NEG", 4)

}
