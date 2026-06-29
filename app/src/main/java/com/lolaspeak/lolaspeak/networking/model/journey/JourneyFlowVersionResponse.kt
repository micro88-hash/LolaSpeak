package com.lolaspeak.lolaspeak.networking.model.journey

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class JourneyFlowVersionResponse(
    @SerializedName("current_flow")
    val currentFlow: String,
    @SerializedName("use_both_flow")
    val useBothFlows: Boolean
)
