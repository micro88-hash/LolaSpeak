package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class FirstLaunchProperties(
    @SerializedName("instance_id")
    val instanceId: String
)
