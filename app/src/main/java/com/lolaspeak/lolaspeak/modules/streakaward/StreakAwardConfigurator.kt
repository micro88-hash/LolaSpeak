package com.lolaspeak.lolaspeak.modules.streakaward

import android.app.Application
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity
import com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractor
import com.lolaspeak.lolaspeak.modules.streakaward.presenter.StreakAwardPresenter
import com.lolaspeak.lolaspeak.modules.streakaward.router.StreakAwardRouter
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import java.lang.ref.WeakReference
object StreakAwardConfigurator {
    private var xi: ,
    private var streakAwardRouter: StreakAwardRouter
    private var streakAwardPresenter: StreakAwardPresenter
    private var application: Application
    fun getStreakGoal(activity: StreakAwardActivity): StreaksReachedGoal {
        return (StreaksReachedGoal) activity.getIntent().getParcelableExtra(StreakAwardActivity.REACHED_GOAL_EXTRA)
    }
}
