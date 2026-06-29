package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class WordsToLearnItem(
    val description: List<String>,
    val id: Int,
    val transcription: String,
    val translation: String,
    @SerializedName("voice_over")
    val voiceOver: String,
    val word: String
)
