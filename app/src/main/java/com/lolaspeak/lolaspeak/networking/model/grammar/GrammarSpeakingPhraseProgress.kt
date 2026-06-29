package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class GrammarSpeakingPhraseProgress(
    val id: Int,
    @SerializedName("phrase_id")
    val phraseId: Int,
    val quality: Int,
    @SerializedName("recognized_text")
    val recognizedText: String
)
