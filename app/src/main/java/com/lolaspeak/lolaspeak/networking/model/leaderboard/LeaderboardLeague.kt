package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.facebook.appevents.iap.InAppPurchaseConstants
import io.sentry.protocol.SentryThread
data class LeaderboardLeague(
    val background: String,
    val current: Boolean,
    val image: String,
    val name: String
)
