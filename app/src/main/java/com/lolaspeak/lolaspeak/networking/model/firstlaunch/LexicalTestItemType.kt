package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

enum class LexicalTestItemType {
    @SerializedName("lex_word_by_image")
    LEX_WORD_BY_IMAGE,
    @SerializedName("lex_combine_words_by_images")
    LEX_COMBINE_WORDS_BY_IMAGES,
    @SerializedName("lex_word_by_image_text")
    LEX_WORD_BY_IMAGE_TEXT,
    @SerializedName("lex_combine_images_by_word")
    LEX_COMBINE_IMAGES_BY_WORD,
    @SerializedName("lex_pos_neg")
    LEX_POS_NEG
}
