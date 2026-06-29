package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class GrammarSpeakingProgressRequest(
    val quality: Int,
    @SerializedName("recognized_string")
    val recognizedString: String
)
