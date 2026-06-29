package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.List
data class WordsProgressPackItem(
    val completed: Boolean,
    val description: List<String>,
    val id: Int,
    @SerializedName("mistake_total")
    val mistakeTotal: Int,
    @SerializedName("train_total")
    val trainTotal: Int,
    val transcription: String,
    val translation: String,
    @SerializedName("voice_over")
    val voiceOver: String,
    val word: String
)
