package com.lolaspeak.lolaspeak.modules.streakdaycompleted.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import java.lang.ref.WeakReference
class StreakDayCompletedRouter : StreakDayCompletedRouterInput {
    private var xi: ,
    fun StreakDayCompletedRouter(activity: WeakReference<StreakDayCompletedActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val streakDayCompletedActivity: StreakDayCompletedActivity = activity.get()
        if (streakDayCompletedActivity != null) {
        streakDayCompletedActivity.finish()
    }
    fun openShareStreak(currentStreaksCount: Int): Unit {
        val streakDayCompletedActivity: StreakDayCompletedActivity = activity.get()
        if (streakDayCompletedActivity != null) {
        val intent: Intent = Intent(streakDayCompletedActivity, (Class<?>) ShareImageActivity.class)
        intent.putExtra(ShareImageActivity.STREAK_COUNT_EXTRA, String.valueOf(currentStreaksCount))
        streakDayCompletedActivity.startActivity(intent)
    }
    fun openStreakAward(reachedGoal: StreaksReachedGoal): Unit {
        val streakDayCompletedActivity: StreakDayCompletedActivity = activity.get()
        if (streakDayCompletedActivity != null) {
        val intent: Intent = Intent(streakDayCompletedActivity, (Class<?>) StreakAwardActivity.class)
        intent.putExtra(StreakAwardActivity.REACHED_GOAL_EXTRA, reachedGoal)
        streakDayCompletedActivity.startActivity(intent)
    }
}
