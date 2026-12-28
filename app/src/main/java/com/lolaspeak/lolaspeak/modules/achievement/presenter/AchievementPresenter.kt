package com.lolaspeak.lolaspeak.modules.achievement.presenter

import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import java.lang.ref.WeakReference

class AchievementPresenter(
    private val activity: WeakReference<AchievementActivityInput>
) : AchievementPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentTitle(isNewAchievement: Boolean) {
        activity.get()?.displayTitle(isNewAchievement)
    }

    override fun presentLogo(image: String) {
        activity.get()?.displayLogo(image)
    }

    override fun presentLogo(resId: Int) {
        activity.get()?.displayLogo(resId)
    }

    override fun presentKind(kind: AchievementKind) {
        activity.get()?.displayKind(kind)
    }

    override fun presentLevel(level: Int) {
        activity.get()?.displayLevel(level)
    }

    override fun presentCourseLogo(image: String) {
        activity.get()?.displayCourseLogo(image)
    }

    override fun presentResult(kind: AchievementKind, totalAmount: Int) {
        activity.get()?.displayResult(kind, totalAmount)
    }

    override fun presentResult(resId: Int) {
        activity.get()?.displayResult(resId)
    }

    override fun shareAchievement(shareImage: String) {
        activity.get()?.shareAchievement(shareImage)
    }
}
