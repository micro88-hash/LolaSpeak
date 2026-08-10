package com.lolaspeak.lolaspeak.database.entity.leaderboard


data class LeaderboardResultData(
    val newLeague: LeaderboardLeague,
    val upperLeague: LeaderboardLeague?,
    val lowerLeague: LeaderboardLeague?,
    val user: LeaderboardResultUser,
    val position: Int,
    val zone: String
)
