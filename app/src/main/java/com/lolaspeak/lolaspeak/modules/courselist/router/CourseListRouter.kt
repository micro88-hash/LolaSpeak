package com.lolaspeak.lolaspeak.modules.courselist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.lang.ref.WeakReference

class CourseListRouter(
    private val activity: WeakReference<CourseListActivity>
) : CourseListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openCourse(courseId: Int) {
        activity.get()?.let { courseListActivity ->
            val intent = Intent(courseListActivity, EpisodesActivity::class.java)
            intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, courseId)
            courseListActivity.startActivity(intent)
        }
    }

    override fun openAchievement(achievement: AchievementItem) {
        activity.get()?.let { courseListActivity ->
            val intent = Intent(courseListActivity, AchievementActivity::class.java)
            intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
            intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
            courseListActivity.startActivity(intent)
        }
    }

    override fun openStreakDayCompleted(streakProgress: StreakProgress) {
        activity.get()?.let { courseListActivity ->
            val intent = Intent(courseListActivity, StreakDayCompletedActivity::class.java)
            intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
            courseListActivity.startActivity(intent)
        }
    }
}
