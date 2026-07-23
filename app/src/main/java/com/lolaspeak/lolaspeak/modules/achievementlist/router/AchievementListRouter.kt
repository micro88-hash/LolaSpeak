package com.lolaspeak.lolaspeak.modules.achievementlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import java.lang.ref.WeakReference

class AchievementListRouter(
    private val activity: WeakReference<AchievementListActivity>
) : AchievementListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openCourse(courseId: Int) {
        val achievementListActivity = activity.get() ?: return
        val intent = Intent(achievementListActivity, EpisodesActivity::class.java)
        intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, courseId)
        achievementListActivity.startActivity(intent)
    }

    override fun openAchievement(item: AchievementItem) {
        val achievementListActivity = activity.get() ?: return
        val intent = Intent(achievementListActivity, AchievementActivity::class.java)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, false)
        achievementListActivity.startActivity(intent)
    }
}
