package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.User
data class LeaderboardUser(
    val avatar: String,
    val me: Boolean,
    @SerializedName("user_id")
    val userId: Int,
    @SerializedName("user_position")
    val userPosition: Int,
    val username: String,
    val xp: Int,
    val zone: String
)
