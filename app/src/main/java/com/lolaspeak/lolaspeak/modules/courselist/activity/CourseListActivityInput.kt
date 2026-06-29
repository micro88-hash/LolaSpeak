package com.lolaspeak.lolaspeak.modules.courselist.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.util.List
interface CourseListActivityInput {

    fun close(): Unit
    fun displayAchievement(achievement: AchievementItem): Unit
    fun displayCourse(courseId: Int): Unit
    fun displayCourseList(courses: List<Course>): Unit
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
}
