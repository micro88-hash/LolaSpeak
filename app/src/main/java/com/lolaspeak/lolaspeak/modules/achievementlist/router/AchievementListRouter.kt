package com.lolaspeak.lolaspeak.modules.achievementlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import java.lang.ref.WeakReference
class AchievementListRouter : AchievementListRouterInput {
    private var xi: ,
    fun AchievementListRouter(activity: WeakReference<AchievementListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val achievementListActivity: AchievementListActivity = activity.get()
        if (achievementListActivity != null) {
        achievementListActivity.finish()
    }
    fun openCourse(courseId: Int): Unit {
        val achievementListActivity: AchievementListActivity = activity.get()
        if (achievementListActivity != null) {
        val intent: Intent = Intent(achievementListActivity, (Class<?>) EpisodesActivity.class)
        intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, courseId)
        achievementListActivity.startActivity(intent)
    }
    fun openAchievement(item: AchievementItem): Unit {
        val achievementListActivity: AchievementListActivity = activity.get()
        if (achievementListActivity != null) {
        val intent: Intent = Intent(achievementListActivity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, false)
        achievementListActivity.startActivity(intent)
    }
}
