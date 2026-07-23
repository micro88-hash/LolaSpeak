package com.lolaspeak.lolaspeak.modules.achievement

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.interactor.AchievementInteractor
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenter
import com.lolaspeak.lolaspeak.modules.achievement.router.AchievementRouter
import java.lang.ref.WeakReference

object AchievementConfigurator {

    fun configure(activity: AchievementActivity) {
        val router = AchievementRouter(WeakReference(activity))
        val presenter = AchievementPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = AchievementInteractor(
            presenter,
            application.mixpanelAnalytics,
            getAchievementItem(activity),
            getIsNewAchievement(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getAchievementItem(activity: AchievementActivity): AchievementItem? {
        return activity.intent.getParcelableExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA)
    }

    private fun getIsNewAchievement(activity: AchievementActivity): Boolean {
        return activity.intent.getBooleanExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, false)
    }
}
