package com.lolaspeak.lolaspeak.networking.model.journey

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.gson.annotations.SerializedName
data class JourneyItemProgressRequest(
    @SerializedName("include_tips")
    val includeTips: Boolean,
    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    val itemId: Int
)
