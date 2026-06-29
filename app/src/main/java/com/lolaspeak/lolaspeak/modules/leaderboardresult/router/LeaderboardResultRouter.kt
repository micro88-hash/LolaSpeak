package com.lolaspeak.lolaspeak.modules.leaderboardresult.router

import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import java.lang.ref.WeakReference
class LeaderboardResultRouter : LeaderboardResultRouterInput {
    private var xi: ,
    fun LeaderboardResultRouter(activity: WeakReference<LeaderboardResultActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val leaderboardResultActivity: LeaderboardResultActivity = activity.get()
        if (leaderboardResultActivity != null) {
        leaderboardResultActivity.finish()
    }
}
