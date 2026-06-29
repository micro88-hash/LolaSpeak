package com.lolaspeak.lolaspeak.modules.leaderboard.presenter

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import io.sentry.rrweb.RRWebSpanEvent
import java.util.List
interface LeaderboardPresenterInput {

    fun close(): Unit
    fun presentLeaderboard(endTimestamp: Long, leagues: List<LeaderboardLeagueItem>, users: List<LeaderboardUserItem>): Unit
    fun presentLoaderState(visible: Boolean): Unit
}
