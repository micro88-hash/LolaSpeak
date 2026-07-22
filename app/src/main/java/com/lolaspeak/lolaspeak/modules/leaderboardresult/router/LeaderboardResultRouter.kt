package com.lolaspeak.lolaspeak.modules.leaderboardresult.router

import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import java.lang.ref.WeakReference

class LeaderboardResultRouter(
    private val activity: WeakReference<LeaderboardResultActivity>
) : LeaderboardResultRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
