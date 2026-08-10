package com.lolaspeak.lolaspeak.database.entity.leaderboard


data class LeaderboardResultData(
    val lowerLeague: LeaderboardLeague?,
    val newLeague: LeaderboardLeague,
    val position: Int,
    val upperLeague: LeaderboardLeague?,
    val user: LeaderboardResultUser,
    val zone: String
)
