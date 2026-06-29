package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WordAlgoTestProperties(
    val model: String,
    @SerializedName("skip_rate")
    val skipRate: Float
)
