package com.lolaspeak.lolaspeak.networking.model.watchpacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class RecommendedWatchVideo(
    val available: Boolean,
    @SerializedName("recommend_cover_image")
    val coverImage: String,
    val id: Int,
    val name: String,
    val pack: RecommendedWatchPack,
    val viewed: Boolean
)
