package com.lolaspeak.lolaspeak.networking.model.words.main

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WordsBuildInPack(
    @SerializedName("available_for_free")
    val availableForFree: Boolean,
    val cover: String,
    @SerializedName("english_level")
    val englishLevel: String,
    val id: Int,
    val position: Int,
    val progress: WordsPackProgress,
    val title: String,
    val translation: String,
    @SerializedName("words_count")
    val wordsCount: Int
)
