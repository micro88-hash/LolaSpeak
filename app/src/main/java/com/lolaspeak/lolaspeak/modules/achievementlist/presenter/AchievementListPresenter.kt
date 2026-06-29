package com.lolaspeak.lolaspeak.modules.achievementlist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivityInput
import java.lang.ref.WeakReference
import java.util.List
class AchievementListPresenter : AchievementListPresenterInput {
    private var xi: ,
    fun AchievementListPresenter(activity: WeakReference<AchievementListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val achievementListActivityInput: AchievementListActivityInput = activity.get()
        if (achievementListActivityInput != null) {
        achievementListActivityInput.close()
    }
    fun presentAchievements(items: List<AchievementItem>): Unit {
        val achievementListActivityInput: AchievementListActivityInput = activity.get()
        if (achievementListActivityInput != null) {
        achievementListActivityInput.displayAchievements(items)
    }
    fun presentCourse(courseId: Int): Unit {
        val achievementListActivityInput: AchievementListActivityInput = activity.get()
        if (achievementListActivityInput != null) {
        achievementListActivityInput.displayCourse(courseId)
    }
    fun presentAchievement(item: AchievementItem): Unit {
        val achievementListActivityInput: AchievementListActivityInput = activity.get()
        if (achievementListActivityInput != null) {
        achievementListActivityInput.displayAchievement(item)
    }
}
