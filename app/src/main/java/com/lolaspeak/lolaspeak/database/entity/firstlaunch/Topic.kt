package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class Topic(
    @ColumnInfo("cover_image")
    val coverImage: String?,
    val icon: String?,
    val id: Int,
    val title: String
)
