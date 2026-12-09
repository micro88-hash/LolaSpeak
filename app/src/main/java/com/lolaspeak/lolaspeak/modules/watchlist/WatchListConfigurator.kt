package com.lolaspeak.lolaspeak.modules.watchlist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity
import com.lolaspeak.lolaspeak.modules.watchlist.interactor.WatchListInteractor
import com.lolaspeak.lolaspeak.modules.watchlist.networking.WatchListNetworking
import com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenter
import com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object WatchListConfigurator {

    fun configure(activity: WatchListActivity) {
        val watchListRouter = WatchListRouter(WeakReference(activity))
        val watchListPresenter = WatchListPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            WatchListInteractor(
                watchListPresenter,
                WatchListNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                application.localStorage,
                PaywallService(NetworkApi.INSTANCE.service),
                LeaderboardMyXpService(
                    WeakReference(activity),
                    LeaderboardNetworking(NetworkApi.INSTANCE.service)
                ),
                getWatchPackId(activity)
            ),
            watchListRouter
        )
    }

    private fun getWatchPackId(activity: WatchListActivity): Int {
        return activity.intent.getIntExtra(WatchListActivity.WATCH_PACK_ID, 0)
    }
}
