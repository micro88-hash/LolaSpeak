package com.lolaspeak.lolaspeak.modules.grammar

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment
import com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor
import com.lolaspeak.lolaspeak.modules.grammar.networking.GrammarNetworking
import com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenter
import com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouter
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object GrammarConfigurator {

    fun configure(fragment: GrammarFragment) {
        val localizedActivity = fragment.activity as? LocalizedActivity ?: return
        val grammarRouter = GrammarRouter(WeakReference(fragment))
        val grammarPresenter = GrammarPresenter(WeakReference(fragment))
        val application = localizedActivity.application as Application
        val leaderboardNetworking = LeaderboardNetworking(NetworkApi.INSTANCE.service)
        fragment.configure(
            GrammarInteractor(
                grammarPresenter,
                application.mixpanelAnalytics,
                GrammarNetworking(NetworkApi.INSTANCE.service),
                ProfileNetworking(NetworkApi.INSTANCE.service),
                leaderboardNetworking,
                LeaderboardMyXpService(WeakReference(localizedActivity), leaderboardNetworking),
                application.localStorage,
                PaywallService(NetworkApi.INSTANCE.service)
            ),
            grammarRouter
        )
    }
}
