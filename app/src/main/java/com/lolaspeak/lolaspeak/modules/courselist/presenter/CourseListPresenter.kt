package com.lolaspeak.lolaspeak.modules.courselist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivityInput
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.lang.ref.WeakReference
import java.util.List
class CourseListPresenter : CourseListPresenterInput {
    private var xi: ,
    fun CourseListPresenter(activity: WeakReference<CourseListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val courseListActivityInput: CourseListActivityInput = activity.get()
        if (courseListActivityInput != null) {
        courseListActivityInput.close()
    }
    fun presentCourse(courseId: Int): Unit {
        val courseListActivityInput: CourseListActivityInput = activity.get()
        if (courseListActivityInput != null) {
        courseListActivityInput.displayCourse(courseId)
    }
    fun presentCourseList(courses: List<Course>): Unit {
        val courseListActivityInput: CourseListActivityInput = activity.get()
        if (courseListActivityInput != null) {
        courseListActivityInput.displayCourseList(courses)
    }
    fun presentAchievement(achievement: AchievementItem): Unit {
        val courseListActivityInput: CourseListActivityInput = activity.get()
        if (courseListActivityInput != null) {
        courseListActivityInput.displayAchievement(achievement)
    }
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val courseListActivityInput: CourseListActivityInput = activity.get()
        if (courseListActivityInput != null) {
        courseListActivityInput.displayStreakDayCompleted(streakProgress)
    }
}
