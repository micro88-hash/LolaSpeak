package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.google.gson.annotations.SerializedName

data class WordsProgressPackItem(
    val id: Int,
    val word: String,
    @SerializedName("train_total")
    val trainTotal: Int,
    @SerializedName("mistake_total")
    val mistakeTotal: Int,
    val completed: Boolean,
    val translation: String,
    val transcription: String,
    @SerializedName("voice_over")
    val voiceOver: String?,
    val description: List<String>?
)
