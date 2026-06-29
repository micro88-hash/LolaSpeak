package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class PaywallCloseProperties(
    @SerializedName("paywall_session_id")
    val paywallSessionId: String,
    @SerializedName("paywall_total_time_seconds")
    val paywallTotalTimeSeconds: Float
)
