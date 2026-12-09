package com.lolaspeak.lolaspeak.database.entity.leaderboard


data class LeaderboardMyXpData(
    val league: LeaderboardLeague,
    val zone: String,
    val userXp: Int,
    val userPosition: Int,
    val avatar: String?,
    val username: String?
)
