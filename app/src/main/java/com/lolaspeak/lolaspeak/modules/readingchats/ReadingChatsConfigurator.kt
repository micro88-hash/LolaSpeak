package com.lolaspeak.lolaspeak.modules.readingchats

import com.lolaspeak.lolaspeak.Application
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
    fun configure(activity: ReadingChatsActivity) {
        val readingChatsRouter = ReadingChatsRouter(WeakReference(activity))
        val readingChatsPresenter = ReadingChatsPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            ReadingChatsInteractor(
                readingChatsPresenter,
                ReadingChatsNetworking(NetworkApi.INSTANCE.service),
                PaywallService(NetworkApi.INSTANCE.service),
                LeaderboardMyXpService(
                    WeakReference(activity),
                    LeaderboardNetworking(NetworkApi.INSTANCE.service)
                ),
                application.localStorage,
                application.mixpanelAnalytics,
                application.proxy
            ),
            readingChatsRouter
        )
    }
}
