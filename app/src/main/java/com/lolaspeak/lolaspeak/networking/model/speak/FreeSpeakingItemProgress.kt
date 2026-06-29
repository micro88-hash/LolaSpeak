package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class FreeSpeakingItemProgress(
    @SerializedName("avg_cefr")
    val averageLevel: String,
    val completed: Boolean,
    @SerializedName("goals_passed")
    val goalsPassed: Int,
    @SerializedName("nativeness_percent")
    val nativeness: Float,
    @SerializedName("quality_avg")
    val quality: Float
)
