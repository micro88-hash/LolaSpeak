package com.lolaspeak.lolaspeak.networking.model.activitytime

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class ActivityTimeResponseData(
    @SerializedName("time_in_seconds")
    val timeInSeconds: Int
)
