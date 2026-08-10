package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.google.gson.annotations.SerializedName

data class WordsUserPackItem(
    val word: WordsPackItemWord,
    @SerializedName("mistake_total")
    val mistakeTotal: Int,
    @SerializedName("train_total")
    val trainTotal: Int,
    val completed: Boolean,
    @SerializedName("is_available_for_practice")
    val isAvailableForPractice: Boolean
)
