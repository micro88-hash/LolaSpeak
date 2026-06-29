package com.lolaspeak.lolaspeak.modules.achievement

import android.app.Application
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.interactor.AchievementInteractor
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenter
import com.lolaspeak.lolaspeak.modules.achievement.router.AchievementRouter
import java.lang.ref.WeakReference
object AchievementConfigurator {
    private var xi: ,
    private var achievementRouter: AchievementRouter
    private var achievementPresenter: AchievementPresenter
    private var application: Application
    fun getAchievementItem(activity: AchievementActivity): AchievementItem {
        return (AchievementItem) activity.getIntent().getParcelableExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA)
    }
    fun getIsNewAchievement(activity: AchievementActivity): Boolean {
        return activity.getIntent().getBooleanExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, false)
    }
}
