package com.lolaspeak.lolaspeak.networking.model.favorites

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class SentenceToWordsResponseItem(
    val description: List<String>,
    val favorites: Boolean,
    val id: Int,
    val lemma: Lemma,
    val transcription: String,
    val translation: String,
    @SerializedName("voice_over")
    val voiceOver: String,
    val word: String,
    val base: String,
    val id: Integer,
    val type: String
)
