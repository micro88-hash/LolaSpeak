package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.tips.TipData

data class Struggle(
    val id: Int,
    val title: String,
    val image: String?,
    @SerializedName("watch_video")
    val watchVideo: TipData
)
