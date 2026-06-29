package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
data class Struggle(
    val id: Int,
    val image: String,
    val title: String,
    @SerializedName("watch_video")
    val watchVideo: TipData
)
