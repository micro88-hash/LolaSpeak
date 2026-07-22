package com.lolaspeak.lolaspeak.modules.leaderboarduser.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity
import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity
import java.lang.ref.WeakReference

class LeaderboardUserRouter(
    private val activity: WeakReference<LeaderboardUserActivity>
) : LeaderboardUserRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openLeaderboardScreen() {
        val intent = Intent(activity.get(), LeaderboardActivity::class.java)
        activity.get()?.startActivity(intent)
        activity.get()?.finish()
    }
}
