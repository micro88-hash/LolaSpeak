package com.lolaspeak.lolaspeak.modules.words

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment
import com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworking
import com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenter
import com.lolaspeak.lolaspeak.modules.words.router.WordsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object WordsConfigurator {
    fun configure(fragment: WordsFragment) {
        val localizedActivity = fragment.activity as? LocalizedActivity ?: return
        val wordsRouter = WordsRouter(WeakReference(fragment))
        val wordsPresenter = WordsPresenter(WeakReference(fragment))
        val application = localizedActivity.application as Application
        val leaderboardNetworking = LeaderboardNetworking(NetworkApi.INSTANCE.service)
        fragment.configure(
            WordsInteractor(
                wordsPresenter,
                application.localStorage,
                WordsNetworking(NetworkApi.INSTANCE.service),
                ProfileNetworking(NetworkApi.INSTANCE.service),
                leaderboardNetworking,
                PaywallService(NetworkApi.INSTANCE.service),
                LeaderboardMyXpService(WeakReference(localizedActivity), leaderboardNetworking),
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(localizedActivity))
            ),
            wordsRouter
        )
    }
}
