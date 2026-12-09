package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn

import com.google.gson.annotations.SerializedName

data class WordsToLearnItem(
    val id: Int,
    val word: String,
    val transcription: String,
    val translation: String,
    val description: List<String>?,
    @SerializedName("voice_over")
    val voiceOver: String?
)
