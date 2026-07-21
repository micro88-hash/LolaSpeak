package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.tips.TipData

data class Struggle(
    val id: Int,
    val image: String?,
    val title: String,
    @ColumnInfo("watch_video")
    val watchVideo: TipData
)
