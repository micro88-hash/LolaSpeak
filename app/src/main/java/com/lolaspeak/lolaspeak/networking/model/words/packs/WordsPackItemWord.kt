package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class WordsPackItemWord(
    val description: List<String>,
    val id: Int,
    val text: String,
    val transcription: String,
    val translation: String,
    @SerializedName("voice_over")
    val voiceOver: String
)
