package com.lolaspeak.lolaspeak.modules.leaderboard.model

import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUser

data class LeaderboardUserItem(
    val id: Int,
    val avatar: String,
    val name: String,
    val xp: Int,
    val zone: LeaderboardZone,
    val me: Boolean,
    val position: Int,
    val isZoneItem: Boolean
) {
    var topColorFraction: Float = 0f
    var bottomColorFraction: Float = 0f

    constructor(model: LeaderboardUser) : this(
        model.userId,
        model.avatar ?: "",
        model.username ?: "",
        model.xp,
        LeaderboardZone.parse(model.zone),
        model.me,
        model.userPosition,
        false
    )

    constructor(id: Int, zone: LeaderboardZone) : this(
        id,
        "",
        "",
        0,
        zone,
        false,
        0,
        true
    )
}
