package com.lolaspeak.lolaspeak.database.entity.leaderboard


data class LeaderboardData(
    val leagues: List<LeaderboardLeague>,
    val users: List<LeaderboardUser>
)
