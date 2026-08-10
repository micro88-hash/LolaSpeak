package com.lolaspeak.lolaspeak.database.entity.leaderboard


data class LeaderboardMyXpData(
    val avatar: String?,
    val league: LeaderboardLeague,
    val userPosition: Int,
    val userXp: Int,
    val username: String?,
    val zone: String
)
