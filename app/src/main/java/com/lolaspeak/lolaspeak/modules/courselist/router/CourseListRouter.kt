package com.lolaspeak.lolaspeak.modules.courselist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.lang.ref.WeakReference
class CourseListRouter : CourseListRouterInput {
    private var xi: ,
    fun CourseListRouter(activity: WeakReference<CourseListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val courseListActivity: CourseListActivity = activity.get()
        if (courseListActivity != null) {
        courseListActivity.finish()
    }
    fun openCourse(courseId: Int): Unit {
        val courseListActivity: CourseListActivity = activity.get()
        if (courseListActivity != null) {
        val intent: Intent = Intent(courseListActivity, (Class<?>) EpisodesActivity.class)
        intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, courseId)
        courseListActivity.startActivity(intent)
    }
    fun openAchievement(achievement: AchievementItem): Unit {
        val courseListActivity: CourseListActivity = activity.get()
        if (courseListActivity != null) {
        val intent: Intent = Intent(courseListActivity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        courseListActivity.startActivity(intent)
    }
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val courseListActivity: CourseListActivity = activity.get()
        if (courseListActivity != null) {
        val intent: Intent = Intent(courseListActivity, (Class<?>) StreakDayCompletedActivity.class)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        courseListActivity.startActivity(intent)
    }
}
