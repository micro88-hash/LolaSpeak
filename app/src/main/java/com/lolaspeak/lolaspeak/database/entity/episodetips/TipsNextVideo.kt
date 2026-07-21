package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.ColumnInfo

data class TipsNextVideo(
    @ColumnInfo("cover_image")
    val coverImage: String?,
    val id: Int,
    val name: String,
    @ColumnInfo("pack_title")
    val packTitle: String
)
