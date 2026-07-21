package com.lolaspeak.lolaspeak.database.entity.leaderboard

import androidx.room.ColumnInfo

data class LeaderboardMyXpData(
    val avatar: String?,
    val league: LeaderboardLeague,
    @ColumnInfo("user_position")
    val userPosition: Int,
    @ColumnInfo("user_xp")
    val userXp: Int,
    val username: String?,
    val zone: String
)
