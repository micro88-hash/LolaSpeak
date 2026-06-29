package com.lolaspeak.lolaspeak.networking.model.tips

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class TipsProgressRequestData(
    val completed: Boolean,
    @SerializedName("journey_unit")
    val journeyUnitId: Integer,
    @SerializedName("tip")
    val tipId: Int
)
