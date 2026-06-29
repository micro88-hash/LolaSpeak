package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class JourneySectionsItemProgress(
    val completed: Int,
    @SerializedName("is_completed")
    val isCompleted: Boolean,
    val total: Int
)
