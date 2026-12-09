package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.google.gson.annotations.SerializedName

data class WordsPracticeResultRequest(
    val word: Int,
    @SerializedName("train_total")
    val trainTotal: Int,
    @SerializedName("mistake_total")
    val mistakeTotal: Int?
)
