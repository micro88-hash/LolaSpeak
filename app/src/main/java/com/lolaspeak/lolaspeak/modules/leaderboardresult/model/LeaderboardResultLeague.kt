package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class LeaderboardResultLeague(
    val image: String,
    val name: String
) : Parcelable
