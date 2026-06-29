package com.lolaspeak.lolaspeak.modules.leaderboard.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import io.sentry.protocol.SentryThread
data class LeaderboardLeagueItem(
    val current: Boolean,
    val image: String,
    val name: String
)
