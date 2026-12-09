package com.lolaspeak.lolaspeak.database.entity.watchpacks


data class RecommendedWatchVideo(
    val id: Int,
    val name: String,
    var coverVideo: String?,
    val coverImage: String?,
    val viewed: Boolean,
    val pack: RecommendedWatchPack?,
    val available: Boolean
)
