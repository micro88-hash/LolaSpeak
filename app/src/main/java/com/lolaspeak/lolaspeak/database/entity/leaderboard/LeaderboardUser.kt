package com.lolaspeak.lolaspeak.database.entity.leaderboard

import androidx.room.ColumnInfo

data class LeaderboardUser(
    @ColumnInfo("user_id")
    val userId: Int,
    val avatar: String?,
    val username: String?,
    val xp: Int,
    val zone: String,
    val me: Boolean,
    @ColumnInfo("user_position")
    val userPosition: Int,
)
