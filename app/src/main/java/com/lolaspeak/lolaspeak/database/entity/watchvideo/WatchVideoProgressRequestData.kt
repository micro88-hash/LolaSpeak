package com.lolaspeak.lolaspeak.database.entity.watchvideo

import androidx.room.ColumnInfo

data class WatchVideoProgressRequestData(
    @ColumnInfo("watch_video")
    val videoId: Int,
    val completed: Boolean,
    val source: String,
    @ColumnInfo("journey_unit")
    val journeyUnitId: Int?
)
