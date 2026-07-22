package com.lolaspeak.lolaspeak.modules.leaderboard.router

import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity
import java.lang.ref.WeakReference

class LeaderboardRouter(
    private val activity: WeakReference<LeaderboardActivity>
) : LeaderboardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
