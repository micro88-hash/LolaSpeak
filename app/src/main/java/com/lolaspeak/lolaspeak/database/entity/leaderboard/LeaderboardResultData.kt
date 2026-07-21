package com.lolaspeak.lolaspeak.database.entity.leaderboard

import androidx.room.ColumnInfo

data class LeaderboardResultData(
    @ColumnInfo("lower_league")
    val lowerLeague: LeaderboardLeague?,
    @ColumnInfo("new_league")
    val newLeague: LeaderboardLeague,
    val position: Int,
    @ColumnInfo("upper_league")
    val upperLeague: LeaderboardLeague?,
    val user: LeaderboardResultUser,
    val zone: String
)
