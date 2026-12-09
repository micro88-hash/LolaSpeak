package com.lolaspeak.lolaspeak.modules.streakdaycompleted

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractor
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter.StreakDayCompletedPresenter
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.router.StreakDayCompletedRouter
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.lang.ref.WeakReference

object StreakDayCompletedConfigurator {

    fun configure(activity: StreakDayCompletedActivity) {
        val router = StreakDayCompletedRouter(WeakReference(activity))
        val presenter = StreakDayCompletedPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            StreakDayCompletedInteractor(
                presenter,
                application.mixpanelAnalytics,
                getAchievementItem(activity)
            ),
            router
        )
    }

    private fun getAchievementItem(activity: StreakDayCompletedActivity): StreakProgress? {
        return activity.intent.getParcelableExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA)
    }
}
