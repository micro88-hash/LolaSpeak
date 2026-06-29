package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class FreeSpeakingTranslateRequest(
    @SerializedName("origin_text")
    val originText: String
)
