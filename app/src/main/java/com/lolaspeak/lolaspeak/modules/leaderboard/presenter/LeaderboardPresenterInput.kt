package com.lolaspeak.lolaspeak.modules.leaderboard.presenter

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem

interface LeaderboardPresenterInput {
    fun close()
    fun presentLeaderboard(
        endTimestamp: Long,
        leagues: List<LeaderboardLeagueItem>,
        users: List<LeaderboardUserItem>
    )
    fun presentLoaderState(visible: Boolean)
}
