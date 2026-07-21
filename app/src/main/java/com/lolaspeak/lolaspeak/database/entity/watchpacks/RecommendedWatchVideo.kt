package com.lolaspeak.lolaspeak.database.entity.watchpacks

import androidx.room.ColumnInfo

data class RecommendedWatchVideo(
    val available: Boolean,
    @ColumnInfo("recommend_cover_image")
    val coverImage: String?,
    @ColumnInfo("cover_video")
    var coverVideo: String?,
    val id: Int,
    val name: String,
    val pack: RecommendedWatchPack?,
    val viewed: Boolean
)
