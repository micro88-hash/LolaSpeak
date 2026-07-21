package com.lolaspeak.lolaspeak.database.entity.recent

import androidx.room.ColumnInfo

data class RecentItem(
    val available: Boolean,
    val cover: String,
    @ColumnInfo("date_time")
    val dateTime: String,
    @ColumnInfo("item_id")
    val itemId: Int,
    @ColumnInfo("kind_of_recent")
    val kindOfRecent: String,
    @ColumnInfo("secondary_title")
    val secondaryTitle: String,
    val title: String
)
