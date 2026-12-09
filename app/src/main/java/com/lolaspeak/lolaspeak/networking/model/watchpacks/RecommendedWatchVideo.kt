package com.lolaspeak.lolaspeak.networking.model.watchpacks

import com.google.gson.annotations.SerializedName

data class RecommendedWatchVideo(
    val id: Int,
    val name: String,
    @SerializedName("cover_video")
    var coverVideo: String?,
    @SerializedName("recommend_cover_image")
    val coverImage: String?,
    val viewed: Boolean,
    val pack: RecommendedWatchPack?,
    val available: Boolean
)
