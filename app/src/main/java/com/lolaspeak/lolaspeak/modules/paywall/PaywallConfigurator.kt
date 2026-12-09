package com.lolaspeak.lolaspeak.modules.paywall

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor
import com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenter
import com.lolaspeak.lolaspeak.modules.paywall.router.PaywallRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object PaywallConfigurator {
    fun configure(activity: PaywallActivity) {
        val application = activity.application as Application
        val paywallRouter = PaywallRouter(WeakReference(activity))
        val paywallPresenter = PaywallPresenter(WeakReference(activity))
        val remoteConfigService = RemoteConfigService()
        val paywallService = PaywallService(NetworkApi.INSTANCE.service)
        val internalAnalytics = InternalAnalytics(WeakReference(activity))
        activity.configure(
            PaywallInteractor(
                paywallPresenter,
                paywallService,
                internalAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                application.mixpanelAnalytics,
                application.localStorage,
                remoteConfigService,
                getActivitySource(activity),
                getEpisodeName(activity)
            ),
            paywallRouter
        )
    }

    private fun getActivitySource(activity: PaywallActivity): Source {
        return activity.intent.getSerializableExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA) as Source
    }

    private fun getEpisodeName(activity: PaywallActivity): String {
        return activity.intent.getStringExtra(PaywallActivity.EPISODE_NAME_EXTRA) ?: ""
    }
}
