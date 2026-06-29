package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import io.sentry.SentryBaseEvent
data class LeaderboardResultData(
    @SerializedName("lower_league")
    val lowerLeague: LeaderboardLeague,
    @SerializedName("new_league")
    val newLeague: LeaderboardLeague,
    val position: Int,
    @SerializedName("upper_league")
    val upperLeague: LeaderboardLeague,
    val user: LeaderboardResultUser,
    val zone: String
)
