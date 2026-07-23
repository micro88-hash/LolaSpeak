package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague
import kotlinx.parcelize.Parcelize

@Parcelize
data class LeaderboardResultLeague(
    val name: String,
    val image: String
) : Parcelable {

    constructor(model: LeaderboardLeague) : this(
        model.name,
        model.image ?: ""
    )
}
