package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class Topic(
    @SerializedName("cover_image")
    val coverImage: String,
    val icon: String,
    val id: Int,
    val title: String
)
