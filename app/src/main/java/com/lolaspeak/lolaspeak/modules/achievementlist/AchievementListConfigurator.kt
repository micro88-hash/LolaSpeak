package com.lolaspeak.lolaspeak.modules.achievementlist

import android.os.Build
import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity
import com.lolaspeak.lolaspeak.modules.achievementlist.interactor.AchievementListInteractor
import com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenter
import com.lolaspeak.lolaspeak.modules.achievementlist.router.AchievementListRouter
import java.lang.ref.WeakReference

object AchievementListConfigurator {
    fun configure(activity: AchievementListActivity) {
        val achievementListRouter = AchievementListRouter(WeakReference(activity))
        val achievementListPresenter = AchievementListPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            AchievementListInteractor(
                achievementListPresenter,
                application.mixpanelAnalytics,
                application.localStorage,
                getAchievements(activity)
            ),
            achievementListRouter
        )
    }

    private fun getAchievements(activity: AchievementListActivity): List<AchievementItem> {
        val achievements = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            activity.intent.getParcelableArrayExtra(AchievementListActivity.ACHIEVEMENTS_LIST_EXTRA,AchievementItem::class.java)
        } else {
            activity.intent.getParcelableArrayExtra(AchievementListActivity.ACHIEVEMENTS_LIST_EXTRA)
                ?.filterIsInstance<AchievementItem>()
                ?.toTypedArray()
        }
        return achievements?.toList() ?: emptyList()
    }
}
