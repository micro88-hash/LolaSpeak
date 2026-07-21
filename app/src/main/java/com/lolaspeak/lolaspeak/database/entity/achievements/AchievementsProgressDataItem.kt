package com.lolaspeak.lolaspeak.database.entity.achievements

import androidx.room.ColumnInfo

data class AchievementsProgressDataItem(
    val amount: Int,
    val id: Int,
    val image: String?,
    val level: Int,
    val progress: Int,
    @ColumnInfo("share_image")
    val shareImage: String?,
    val type: String
)
