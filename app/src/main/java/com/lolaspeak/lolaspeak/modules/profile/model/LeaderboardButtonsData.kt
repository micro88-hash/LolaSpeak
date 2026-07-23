package com.lolaspeak.lolaspeak.modules.profile.model

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse

data class LeaderboardButtonsData(
    val assigned: Boolean,
    val xp: Int,
    val position: Int,
    val zone: LeaderboardZone,
    val username: String,
    val avatar: String,
    val leagueName: String,
    val leagueImage: String,
    val leagueBackground: String
) {
    constructor() : this(
        assigned = false,
        xp = 0,
        position = 0,
        zone = LeaderboardZone.MIDDLE,
        username = "",
        avatar = "",
        leagueName = "",
        leagueImage = "",
        leagueBackground = ""
    )

    constructor(response: LeaderboardMyXpResponse) : this(
        assigned = response.assigned,
        xp = response.data?.userXp ?: 0,
        position = response.data?.userPosition ?: 0,
        zone = LeaderboardZone.parse(response.data?.zone ?: ""),
        username = response.data?.username ?: "",
        avatar = response.data?.avatar ?: "",
        leagueName = response.data?.league?.name ?: "",
        leagueImage = response.data?.league?.image ?: "",
        leagueBackground = response.data?.league?.background ?: ""
    )
}
