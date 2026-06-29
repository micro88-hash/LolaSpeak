package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class GrammarSpeakingCompareRequest(
    @SerializedName("user_sentence")
    val userSentence: String
)
