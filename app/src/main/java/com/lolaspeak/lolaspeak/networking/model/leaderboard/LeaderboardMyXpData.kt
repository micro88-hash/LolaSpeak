package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.User
data class LeaderboardMyXpData(
    val avatar: String,
    val league: LeaderboardLeague,
    @SerializedName("user_position")
    val userPosition: Int,
    @SerializedName("user_xp")
    val userXp: Int,
    val username: String,
    val zone: String
)
