package com.lolaspeak.lolaspeak.networking.model.progress

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class EpisodesCompletedCountData(
    @SerializedName("episodes_completed")
    val episodesCompleted: Int
)
