package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultUser as NetworkLeaderboardResultUser

@Parcelize
data class LeaderboardResultUser(
    val avatar: String,
    val username: String
) : Parcelable {

    constructor(model: NetworkLeaderboardResultUser) : this(
        model.avatar ?: "",
        model.username ?: ""
    )
}
