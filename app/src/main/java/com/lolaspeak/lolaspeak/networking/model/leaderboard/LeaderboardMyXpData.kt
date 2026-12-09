package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.google.gson.annotations.SerializedName

data class LeaderboardMyXpData(
    val league: LeaderboardLeague,
    val zone: String,
    @SerializedName("user_xp")
    val userXp: Int,
    @SerializedName("user_position")
    val userPosition: Int,
    val avatar: String?,
    val username: String?
)
