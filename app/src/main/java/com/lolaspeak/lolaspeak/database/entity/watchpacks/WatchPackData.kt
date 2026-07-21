package com.lolaspeak.lolaspeak.database.entity.watchpacks

import androidx.room.ColumnInfo

data class WatchPackData(
    @ColumnInfo("completed_count")
    val completedCount: Int,
    @ColumnInfo("cover_shape")
    val coverShape: String,
    val id: Int,
    @ColumnInfo("is_whole_collection")
    val isWholeCollection: Boolean,
    val items: List<WatchVideoPreview>,
    val meta: String?,
    val title: String,
    @ColumnInfo("total_count")
    val totalCount: Int
)
