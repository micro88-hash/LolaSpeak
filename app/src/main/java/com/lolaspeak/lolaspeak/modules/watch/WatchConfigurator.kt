package com.lolaspeak.lolaspeak.modules.watch

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment
import com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractor
import com.lolaspeak.lolaspeak.modules.watch.networking.WatchNetworking
import com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenter
import com.lolaspeak.lolaspeak.modules.watch.router.WatchRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import java.lang.ref.WeakReference

object WatchConfigurator {

    fun configure(fragment: WatchFragment) {
        val localizedActivity = fragment.activity as? LocalizedActivity ?: return
        val router = WatchRouter(WeakReference(fragment))
        val presenter = WatchPresenter(WeakReference(fragment))
        val application = localizedActivity.application as Application
        val leaderboardNetworking = LeaderboardNetworking(NetworkApi.INSTANCE.service)
        val interactor = WatchInteractor(
            presenter,
            application.localStorage,
            application.proxy,
            WatchNetworking(NetworkApi.INSTANCE.service),
            ProfileNetworking(NetworkApi.INSTANCE.service),
            leaderboardNetworking,
            LeaderboardMyXpService(WeakReference(localizedActivity), leaderboardNetworking),
            application.mixpanelAnalytics
        )
        fragment.configure(interactor, router)
    }
}
