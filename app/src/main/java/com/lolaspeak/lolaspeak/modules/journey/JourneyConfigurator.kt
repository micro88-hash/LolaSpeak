package com.lolaspeak.lolaspeak.modules.journey

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment
import com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenter
import com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouter
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object JourneyConfigurator {
    fun configure(fragment: JourneyFragment) {
        val localizedActivity = fragment.activity as? LocalizedActivity ?: return
        val journeyRouter = JourneyRouter(WeakReference(fragment))
        val journeyPresenter = JourneyPresenter(WeakReference(fragment))
        val application = localizedActivity.application as Application
        fragment.configure(
            JourneyInteractor(
                journeyPresenter,
                application.localStorage,
                PaywallService(NetworkApi.INSTANCE.service),
                JourneyNetworking(NetworkApi.INSTANCE.service),
                ProfileNetworking(NetworkApi.INSTANCE.service),
                LeaderboardNetworking(NetworkApi.INSTANCE.service),
                RemoteConfigService(),
                LeaderboardMyXpService(
                    WeakReference(localizedActivity),
                    LeaderboardNetworking(NetworkApi.INSTANCE.service)
                ),
                application.mixpanelAnalytics,
                InternalAnalytics(WeakReference(localizedActivity)),
                InternalAnalyticsV2(WeakReference(localizedActivity))
            ),
            journeyRouter
        )
    }
}
