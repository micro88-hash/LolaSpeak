package com.lolaspeak.lolaspeak.database.entity.challenges

import androidx.room.ColumnInfo

data class ChallengeDetailsItem(
    val available: Boolean,
    @ColumnInfo("available_at")
    val availableAt: Long?,
    val cover: String?,
    val description: String?,
    val id: Int,
    val position: Int,
    val progress: Float,
    val title: String
)
