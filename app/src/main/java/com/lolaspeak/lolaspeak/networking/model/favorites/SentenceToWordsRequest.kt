package com.lolaspeak.lolaspeak.networking.model.favorites

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class SentenceToWordsRequest(
    @SerializedName("english_level")
    val englishLevel: String,
    @SerializedName("phrase_id")
    val phraseId: Integer,
    val sentence: String
)
