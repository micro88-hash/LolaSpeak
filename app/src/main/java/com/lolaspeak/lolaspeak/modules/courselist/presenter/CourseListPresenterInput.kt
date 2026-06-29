package com.lolaspeak.lolaspeak.modules.courselist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.util.List
interface CourseListPresenterInput {

    fun close(): Unit
    fun presentAchievement(achievement: AchievementItem): Unit
    fun presentCourse(courseId: Int): Unit
    fun presentCourseList(courses: List<Course>): Unit
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit
}
