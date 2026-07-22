package com.lolaspeak.lolaspeak.modules.leaderboard.activity

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem

interface LeaderboardActivityInput {
    fun close()
    fun displayLeaderboard(
        endTimestamp: Long,
        leagues: List<LeaderboardLeagueItem>,
        users: List<LeaderboardUserItem>
    )
    fun displayLoaderState(visible: Boolean)
}
