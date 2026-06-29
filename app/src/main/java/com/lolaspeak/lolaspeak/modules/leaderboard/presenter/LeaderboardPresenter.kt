package com.lolaspeak.lolaspeak.modules.leaderboard.presenter

import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivityInput
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import io.sentry.rrweb.RRWebSpanEvent
import java.lang.ref.WeakReference
import java.util.List
class LeaderboardPresenter : LeaderboardPresenterInput {
    private var xi: ,
    fun LeaderboardPresenter(activity: WeakReference<LeaderboardActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val leaderboardActivityInput: LeaderboardActivityInput = activity.get()
        if (leaderboardActivityInput != null) {
        leaderboardActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val leaderboardActivityInput: LeaderboardActivityInput = activity.get()
        if (leaderboardActivityInput != null) {
        leaderboardActivityInput.displayLoaderState(visible)
    }
    fun presentLeaderboard(endTimestamp: Long, leagues: List<LeaderboardLeagueItem>, users: List<LeaderboardUserItem>): Unit {
        val leaderboardActivityInput: LeaderboardActivityInput = activity.get()
        if (leaderboardActivityInput != null) {
        leaderboardActivityInput.displayLeaderboard(endTimestamp, leagues, users)
    }
}
