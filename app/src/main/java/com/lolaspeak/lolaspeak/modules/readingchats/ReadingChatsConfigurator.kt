package com.lolaspeak.lolaspeak.modules.readingchats

import android.app.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity
import com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworking
import com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenter
import com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference
object ReadingChatsConfigurator {
    private var xi: ,
    private var readingChatsRouter: ReadingChatsRouter
    private var readingChatsPresenter: ReadingChatsPresenter
    private var application: Application
    private var application2: Application
}
