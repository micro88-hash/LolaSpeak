package com.lolaspeak.lolaspeak.modules.watchlist

import android.app.Application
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
    private var xi: ,
    private var watchListRouter: WatchListRouter
    private var watchListPresenter: WatchListPresenter
    private var application: Application
    private var application2: Application
    fun getWatchPackId(activity: WatchListActivity): Int {
        return activity.getIntent().getIntExtra(WatchListActivity.WATCH_PACK_ID, 0)
    }
}
