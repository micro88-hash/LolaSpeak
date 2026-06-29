package com.lolaspeak.lolaspeak.modules.paywall

import android.app.Application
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
import java.io.Serializable
import java.lang.ref.WeakReference
object PaywallConfigurator {
    private var xi: ,
    private var application: Application
    private var application2: Application
    private var paywallRouter: PaywallRouter
    private var paywallPresenter: PaywallPresenter
    private var remoteConfigService: RemoteConfigService
    private var paywallService: PaywallService
    private var internalAnalytics: InternalAnalytics
    fun getActivitySource(activity: PaywallActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
    fun getEpisodeName(activity: PaywallActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("EPISODE_NAME_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
}
