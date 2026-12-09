package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import kotlinx.parcelize.Parcelize
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultData as NetworkLeaderboardResultData

@Parcelize
data class LeaderboardResultData(
    val newLeague: LeaderboardResultLeague,
    val upperLeague: LeaderboardResultLeague?,
    val lowerLeague: LeaderboardResultLeague?,
    val user: LeaderboardResultUser,
    val position: Int,
    val zone: LeaderboardZone
) : Parcelable {

    constructor(model: NetworkLeaderboardResultData) : this(
        newLeague = LeaderboardResultLeague(model.newLeague),
        upperLeague = model.upperLeague?.let { LeaderboardResultLeague(it) },
        lowerLeague = model.lowerLeague?.let { LeaderboardResultLeague(it) },
        user = LeaderboardResultUser(model.user),
        position = model.position,
        zone = LeaderboardZone.parse(model.zone)
    )
}
