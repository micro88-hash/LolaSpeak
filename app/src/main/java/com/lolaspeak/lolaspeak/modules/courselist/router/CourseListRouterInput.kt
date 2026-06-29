package com.lolaspeak.lolaspeak.modules.courselist.router

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
interface CourseListRouterInput {

    fun close(): Unit
    fun openAchievement(achievement: AchievementItem): Unit
    fun openCourse(courseId: Int): Unit
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit
}
