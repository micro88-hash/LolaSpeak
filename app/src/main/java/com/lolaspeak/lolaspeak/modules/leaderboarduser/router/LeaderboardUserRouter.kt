package com.lolaspeak.lolaspeak.modules.leaderboarduser.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity
import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity
import java.lang.ref.WeakReference
class LeaderboardUserRouter : LeaderboardUserRouterInput {
    private var xi: ,
    fun LeaderboardUserRouter(activity: WeakReference<LeaderboardUserActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val leaderboardUserActivity: LeaderboardUserActivity = activity.get()
        if (leaderboardUserActivity != null) {
        leaderboardUserActivity.finish()
    }
    fun openLeaderboardScreen(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) LeaderboardActivity.class)
        val leaderboardUserActivity: LeaderboardUserActivity = activity.get()
        if (leaderboardUserActivity != null) {
        leaderboardUserActivity.startActivity(intent)
        val leaderboardUserActivity2: LeaderboardUserActivity = activity.get()
        if (leaderboardUserActivity2 != null) {
        leaderboardUserActivity2.finish()
    }
}
