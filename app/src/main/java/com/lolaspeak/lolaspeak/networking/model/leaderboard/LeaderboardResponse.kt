package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import io.sentry.rrweb.RRWebSpanEvent
data class LeaderboardResponse(
    val assigned: Boolean,
    val data: LeaderboardData,
    @SerializedName("end_timestamp")
    val endTimestamp: Long
)
