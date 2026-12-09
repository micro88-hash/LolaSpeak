package com.lolaspeak.lolaspeak.modules.winbackoffer

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor
import com.lolaspeak.lolaspeak.modules.winbackoffer.networking.WinbackOfferNetworking
import com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenter
import com.lolaspeak.lolaspeak.modules.winbackoffer.router.WinbackOfferRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object WinbackOfferConfigurator {

    fun configure(activity: WinbackOfferActivity) {
        val application = activity.application as Application
        val router = WinbackOfferRouter(WeakReference(activity))
        val presenter = WinbackOfferPresenter(WeakReference(activity))
        val remoteConfigService = RemoteConfigService()
        val paywallService = PaywallService(NetworkApi.INSTANCE.service)
        val mixpanelAnalytics = application.mixpanelAnalytics
        val interactor = WinbackOfferInteractor(
            presenter,
            WinbackOfferNetworking(NetworkApi.INSTANCE.service),
            paywallService,
            InternalAnalytics(WeakReference(activity)),
            InternalAnalyticsV2(WeakReference(activity)),
            mixpanelAnalytics,
            application.localStorage,
            remoteConfigService,
            getActivitySource(activity),
            getEpisodeName(activity),
            getIsFirstOffer(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getActivitySource(activity: WinbackOfferActivity): Source {
        return activity.intent.getSerializableExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA) as Source
    }

    private fun getEpisodeName(activity: WinbackOfferActivity): String {
        return activity.intent.getStringExtra(WinbackOfferActivity.EPISODE_NAME_EXTRA) ?: ""
    }

    private fun getIsFirstOffer(activity: WinbackOfferActivity): Boolean {
        return activity.intent.getBooleanExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
    }
}
