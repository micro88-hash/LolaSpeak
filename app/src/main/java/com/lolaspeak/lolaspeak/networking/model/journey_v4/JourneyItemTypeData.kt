package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class JourneyItemTypeData(
    val disabled: Boolean,
    @SerializedName("item_type")
    val itemType: String
)
