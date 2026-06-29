package com.lolaspeak.lolaspeak.modules.winbackoffer

import android.app.Application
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
import java.io.Serializable
import java.lang.ref.WeakReference
object WinbackOfferConfigurator {
    private var xi: ,
    private var application: Application
    private var application2: Application
    private var winbackOfferRouter: WinbackOfferRouter
    private var winbackOfferPresenter: WinbackOfferPresenter
    private var remoteConfigService: RemoteConfigService
    fun getActivitySource(activity: WinbackOfferActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
    fun getEpisodeName(activity: WinbackOfferActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("EPISODE_NAME_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getIsFirstOffer(activity: WinbackOfferActivity): Boolean {
        return activity.getIntent().getBooleanExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
    }
}
