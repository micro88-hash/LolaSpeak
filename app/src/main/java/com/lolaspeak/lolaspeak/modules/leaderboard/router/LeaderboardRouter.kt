package com.lolaspeak.lolaspeak.modules.leaderboard.router

import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity
import java.lang.ref.WeakReference
class LeaderboardRouter : LeaderboardRouterInput {
    private var xi: ,
    fun LeaderboardRouter(activity: WeakReference<LeaderboardActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val leaderboardActivity: LeaderboardActivity = activity.get()
        if (leaderboardActivity != null) {
        leaderboardActivity.finish()
    }
}
