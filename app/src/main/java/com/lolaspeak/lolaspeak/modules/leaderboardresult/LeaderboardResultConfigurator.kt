package com.lolaspeak.lolaspeak.modules.leaderboardresult

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor.LeaderboardResultInteractor
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenter
import com.lolaspeak.lolaspeak.modules.leaderboardresult.router.LeaderboardResultRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object LeaderboardResultConfigurator {
    fun configure(activity: LeaderboardResultActivity) {
        val leaderboardResultRouter = LeaderboardResultRouter(WeakReference(activity))
        val leaderboardResultPresenter = LeaderboardResultPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            LeaderboardResultInteractor(
                leaderboardResultPresenter,
                LeaderboardNetworking(NetworkApi.INSTANCE.service),
                application.localStorage,
                application.mixpanelAnalytics,
                getLeaderboardResultData(activity)
            ),
            leaderboardResultRouter
        )
    }

    private fun getLeaderboardResultData(activity: LeaderboardResultActivity): LeaderboardResultData? {
        return activity.intent.getParcelableExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA)
    }
}
