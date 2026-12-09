package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.google.gson.annotations.SerializedName

data class WordsBuiltInPackItem(
    val id: Int,
    val word: WordsPackItemWord,
    val position: Int,
    val pack: Int,
    @SerializedName("mistake_total")
    val mistakeTotal: Int,
    @SerializedName("train_total")
    val trainTotal: Int,
    val completed: Boolean
)
