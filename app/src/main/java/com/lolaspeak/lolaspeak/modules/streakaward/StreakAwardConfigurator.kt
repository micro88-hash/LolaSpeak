package com.lolaspeak.lolaspeak.modules.streakaward

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity
import com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractor
import com.lolaspeak.lolaspeak.modules.streakaward.presenter.StreakAwardPresenter
import com.lolaspeak.lolaspeak.modules.streakaward.router.StreakAwardRouter
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import java.lang.ref.WeakReference

object StreakAwardConfigurator {

    fun configure(activity: StreakAwardActivity) {
        val streakAwardRouter = StreakAwardRouter(WeakReference(activity))
        val streakAwardPresenter = StreakAwardPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            StreakAwardInteractor(
                streakAwardPresenter,
                application.mixpanelAnalytics,
                getStreakGoal(activity)
            ),
            streakAwardRouter
        )
    }

    private fun getStreakGoal(activity: StreakAwardActivity): StreaksReachedGoal? {
        return activity.intent.getParcelableExtra(StreakAwardActivity.REACHED_GOAL_EXTRA)
    }
}
