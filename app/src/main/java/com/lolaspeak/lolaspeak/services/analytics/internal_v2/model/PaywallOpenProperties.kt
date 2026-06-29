package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class PaywallOpenProperties(
    @SerializedName("paywall_session_id")
    val paywallSessionId: String,
    @SerializedName("paywall_type")
    val paywallType: String
)
