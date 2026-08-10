package com.lolaspeak.lolaspeak.database.entity.watchpacks


data class RecommendedWatchVideo(
    val available: Boolean,
    val coverImage: String?,
    var coverVideo: String?,
    val id: Int,
    val name: String,
    val pack: RecommendedWatchPack?,
    val viewed: Boolean
)
