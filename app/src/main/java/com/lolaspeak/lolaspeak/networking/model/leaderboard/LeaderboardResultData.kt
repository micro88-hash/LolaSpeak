package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.google.gson.annotations.SerializedName

data class LeaderboardResultData(
    @SerializedName("new_league")
    val newLeague: LeaderboardLeague,
    @SerializedName("upper_league")
    val upperLeague: LeaderboardLeague?,
    @SerializedName("lower_league")
    val lowerLeague: LeaderboardLeague?,
    val user: LeaderboardResultUser,
    val position: Int,
    val zone: String
)
