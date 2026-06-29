package com.lolaspeak.lolaspeak.networking.model.challenges

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class ChallengeDetailsItem(
    val available: Boolean,
    @SerializedName("available_at")
    val availableAt: Long,
    val cover: String,
    val description: String,
    val id: Int,
    val position: Int,
    val progress: Float,
    val title: String
)
