package com.lolaspeak.lolaspeak.modules.profile

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractor
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenter
import com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object ProfileConfigurator {

    fun configure(activity: ProfileActivity) {
        val router = ProfileRouter(WeakReference(activity))
        val presenter = ProfilePresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            ProfileInteractor(
                presenter,
                application.localStorage,
                RemoteConfigService(),
                PaywallService(NetworkApi.INSTANCE.service),
                ProfileNetworking(NetworkApi.INSTANCE.service),
                LeaderboardNetworking(NetworkApi.INSTANCE.service),
                getScrollToStreak(activity),
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity))
            ),
            router
        )
    }

    private fun getScrollToStreak(activity: ProfileActivity): Boolean {
        return activity.intent.getBooleanExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, false)
    }
}
