package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName

data class WordsBuildInPack(
    val id: Int,
    val title: String,
    val cover: String?,
    val position: Int,
    val translation: String,
    @SerializedName("words_count")
    val wordsCount: Int,
    val progress: WordsPackProgress,
    @SerializedName("available_for_free")
    val availableForFree: Boolean,
    @SerializedName("english_level")
    val englishLevel: String?
)
