package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.google.gson.annotations.SerializedName

data class WordsPackItemWord(
    val id: Int,
    val transcription: String,
    val translation: String,
    val text: String,
    @SerializedName("voice_over")
    val voiceOver: String?,
    val description: List<String>?
)
