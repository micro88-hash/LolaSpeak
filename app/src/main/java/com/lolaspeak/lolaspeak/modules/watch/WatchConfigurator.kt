package com.lolaspeak.lolaspeak.modules.watch

import android.app.Application
import androidx.fragment.app.FragmentActivity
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
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
object WatchConfigurator {
    private var xi: ,
    private var activity: FragmentActivity
    private var localizedActivity: LocalizedActivity
    private var watchRouter: WatchRouter
    private var watchPresenter: WatchPresenter
    private var application: Application
    private var application2: Application
    private var leaderboardNetworking: LeaderboardNetworking
}
