package com.lolaspeak.lolaspeak.modules.leaderboard

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractor
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.leaderboard.presenter.LeaderboardPresenter
import com.lolaspeak.lolaspeak.modules.leaderboard.router.LeaderboardRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object LeaderboardConfigurator {
    fun configure(activity: LeaderboardActivity) {
        val leaderboardRouter = LeaderboardRouter(WeakReference(activity))
        val leaderboardPresenter = LeaderboardPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            LeaderboardInteractor(
                leaderboardPresenter,
                LeaderboardNetworking(NetworkApi.INSTANCE.service),
                RemoteConfigService(),
                application.mixpanelAnalytics
            ),
            leaderboardRouter
        )
    }
}
