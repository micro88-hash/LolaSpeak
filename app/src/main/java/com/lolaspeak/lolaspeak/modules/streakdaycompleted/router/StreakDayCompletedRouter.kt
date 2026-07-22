package com.lolaspeak.lolaspeak.modules.streakdaycompleted.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import java.lang.ref.WeakReference

class StreakDayCompletedRouter(
    private val activity: WeakReference<StreakDayCompletedActivity>
) : StreakDayCompletedRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openShareStreak(currentStreaksCount: Int) {
        val streakDayCompletedActivity = activity.get()
        if (streakDayCompletedActivity != null) {
            val intent = Intent(streakDayCompletedActivity, ShareImageActivity::class.java)
            intent.putExtra(
                ShareImageActivity.STREAK_COUNT_EXTRA,
                currentStreaksCount.toString()
            )
            streakDayCompletedActivity.startActivity(intent)
        }
    }

    override fun openStreakAward(reachedGoal: StreaksReachedGoal) {
        val streakDayCompletedActivity = activity.get()
        if (streakDayCompletedActivity != null) {
            val intent = Intent(streakDayCompletedActivity, StreakAwardActivity::class.java)
            intent.putExtra(StreakAwardActivity.REACHED_GOAL_EXTRA, reachedGoal)
            streakDayCompletedActivity.startActivity(intent)
        }
    }
}
