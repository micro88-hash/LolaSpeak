package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class FreeSpeakingByTopicsResponse(
    val categories: List<FreeSpeakingCategory>,
    @SerializedName("free_speaking")
    val freeSpeaking: FreeSpeakingData
)
