package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class LeaderboardData(
    val leagues: List<LeaderboardLeague>,
    val users: List<LeaderboardUser>
)
