package com.lolaspeak.lolaspeak.database.entity.streak

import androidx.room.ColumnInfo

data class StreakData(
    val date: String,
    val state: String,
    @ColumnInfo("is_freeze")
    val isFreeze: Boolean = false,
)
