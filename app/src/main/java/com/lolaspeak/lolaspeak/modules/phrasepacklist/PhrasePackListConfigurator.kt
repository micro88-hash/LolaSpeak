package com.lolaspeak.lolaspeak.modules.phrasepacklist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity
import com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor
import com.lolaspeak.lolaspeak.modules.phrasepacklist.networking.PhrasePackListNetworking
import com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenter
import com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouter
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object PhrasePackListConfigurator {
    fun configure(activity: PhrasePackListActivity) {
        val router = PhrasePackListRouter(WeakReference(activity))
        val presenter = PhrasePackListPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = PhrasePackListInteractor(
            presenter,
            PhrasePackListNetworking(NetworkApi.INSTANCE.service),
            ProfileNetworking(NetworkApi.INSTANCE.service),
            PaywallService(NetworkApi.INSTANCE.service),
            LeaderboardMyXpService(
                WeakReference(activity),
                LeaderboardNetworking(NetworkApi.INSTANCE.service)
            ),
            application.mixpanelAnalytics
        )
        activity.configure(interactor, router)
    }
}
