package com.lolaspeak.lolaspeak.modules.unitcompleted.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import java.util.List
data class LeaderboardData(
    val leaderboardEndTimestamp: Long,
    val leaderboardLeagues: List<LeaderboardLeagueItem>,
    val leaderboardUsers: List<LeaderboardUserItem>
)
