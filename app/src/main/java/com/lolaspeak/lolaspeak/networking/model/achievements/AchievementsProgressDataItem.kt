package com.lolaspeak.lolaspeak.networking.model.achievements

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class AchievementsProgressDataItem(
    val amount: Int,
    val id: Int,
    val image: String,
    val level: Int,
    val progress: Int,
    @SerializedName("share_image")
    val shareImage: String,
    val type: String
)
