package com.lolaspeak.lolaspeak.modules.halloffame.presenter

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
import java.lang.ref.WeakReference

class HallOfFamePresenter(
    private val activity: WeakReference<HallOfFameActivityInput>
) : HallOfFamePresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentLoscarAwards(loscarAwardsItems: List<AchievementItem>) {
        activity.get()?.displayLoscarAwards(loscarAwardsItems)
    }

    override fun presentCourse(courseId: Int) {
        activity.get()?.displayCourse(courseId)
    }

    override fun presentAchievementsList(achievements: List<Parcelable>) {
        activity.get()?.displayAchievementsList(achievements)
    }

    override fun presentLordOfTime(lordOfTimeItems: List<AchievementItem>) {
        activity.get()?.displayLordOfTime(lordOfTimeItems)
    }

    override fun presentPronunciationGuru(pronunciationGuruItems: List<AchievementItem>) {
        activity.get()?.displayPronunciationGuru(pronunciationGuruItems)
    }

    override fun presentSpeakingMaster(speakingMasterItems: List<AchievementItem>) {
        activity.get()?.displaySpeakingMaster(speakingMasterItems)
    }

    override fun presentStreakPower(streakPowerItems: List<AchievementItem>) {
        activity.get()?.displayStreakPower(streakPowerItems)
    }

    override fun presentAchievement(item: AchievementItem, isNew: Boolean) {
        activity.get()?.displayAchievement(item, isNew)
    }
}
