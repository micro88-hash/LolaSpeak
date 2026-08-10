package com.lolaspeak.lolaspeak.database.entity.leaderboard


data class LeaderboardUser(
    val userId: Int,
    val avatar: String?,
    val username: String?,
    val xp: Int,
    val zone: String,
    val me: Boolean,
    val userPosition: Int,
)
