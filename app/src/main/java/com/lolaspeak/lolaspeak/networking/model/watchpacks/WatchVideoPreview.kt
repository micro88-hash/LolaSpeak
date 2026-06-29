package com.lolaspeak.lolaspeak.networking.model.watchpacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WatchVideoPreview(
    val available: Boolean,
    @SerializedName("cover_image")
    val coverImage: String,
    val duration: Float,
    val id: Int,
    val name: String,
    val status: String
)
