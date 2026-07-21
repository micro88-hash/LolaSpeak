package com.lolaspeak.lolaspeak.database.entity.youtubevideo

import androidx.room.ColumnInfo

data class YoutubeVideo(
    val position: Int,
    @ColumnInfo("video_id")
    val videoId: String,
    val image: String?
)
