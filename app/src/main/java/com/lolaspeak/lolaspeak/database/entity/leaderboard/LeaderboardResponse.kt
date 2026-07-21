package com.lolaspeak.lolaspeak.database.entity.leaderboard

import androidx.room.ColumnInfo

data class LeaderboardResponse(
    @ColumnInfo("end_timestamp")
    val endTimestamp: Long,
    val assigned: Boolean,
    val data: LeaderboardData
)
