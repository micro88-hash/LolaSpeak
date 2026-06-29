package com.lolaspeak.lolaspeak.modules.leaderboard

import android.app.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractor
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.leaderboard.presenter.LeaderboardPresenter
import com.lolaspeak.lolaspeak.modules.leaderboard.router.LeaderboardRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference
object LeaderboardConfigurator {
    private var xi: ,
    private var leaderboardRouter: LeaderboardRouter
    private var leaderboardPresenter: LeaderboardPresenter
    private var application: Application
}
