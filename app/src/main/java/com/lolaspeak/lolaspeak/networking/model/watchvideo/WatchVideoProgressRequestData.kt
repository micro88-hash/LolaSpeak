package com.lolaspeak.lolaspeak.networking.model.watchvideo

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class WatchVideoProgressRequestData(
    val completed: Boolean,
    @SerializedName("journey_unit")
    val journeyUnitId: Integer,
    val source: String,
    @SerializedName("watch_video")
    val videoId: Int
)
