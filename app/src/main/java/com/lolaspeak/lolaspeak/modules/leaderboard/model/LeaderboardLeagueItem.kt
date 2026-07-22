package com.lolaspeak.lolaspeak.modules.leaderboard.model

import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague

data class LeaderboardLeagueItem(
    val name: String,
    val image: String,
    val current: Boolean
) {
    constructor(model: LeaderboardLeague) : this(
        model.name,
        model.image ?: "",
        model.current
    )
}
