package com.lolaspeak.lolaspeak.modules.leaderboard.activity

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import io.sentry.rrweb.RRWebSpanEvent
import java.util.List
interface LeaderboardActivityInput {

    fun close(): Unit
    fun displayLeaderboard(endTimestamp: Long, leagues: List<LeaderboardLeagueItem>, users: List<LeaderboardUserItem>): Unit
    fun displayLoaderState(visible: Boolean): Unit
}
