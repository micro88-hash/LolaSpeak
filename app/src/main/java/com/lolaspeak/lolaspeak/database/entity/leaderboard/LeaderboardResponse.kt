package com.lolaspeak.lolaspeak.database.entity.leaderboard


data class LeaderboardResponse(
    val endTimestamp: Long,
    val assigned: Boolean,
    val data: LeaderboardData
)
