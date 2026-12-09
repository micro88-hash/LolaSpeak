package com.lolaspeak.lolaspeak.modules.achievementlist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivityInput
import java.lang.ref.WeakReference

class AchievementListPresenter(
    private val activity: WeakReference<AchievementListActivityInput>
) : AchievementListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentAchievements(items: List<AchievementItem>) {
        activity.get()?.displayAchievements(items)
    }

    override fun presentCourse(courseId: Int) {
        activity.get()?.displayCourse(courseId)
    }

    override fun presentAchievement(item: AchievementItem) {
        activity.get()?.displayAchievement(item)
    }
}
