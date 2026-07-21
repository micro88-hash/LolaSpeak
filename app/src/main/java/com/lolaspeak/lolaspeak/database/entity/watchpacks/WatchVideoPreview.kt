package com.lolaspeak.lolaspeak.database.entity.watchpacks

import androidx.room.ColumnInfo

data class WatchVideoPreview(
    val available: Boolean,
    @ColumnInfo("cover_image")
    val coverImage: String?,
    val duration: Float,
    val id: Int,
    val name: String,
    val status: String
)
