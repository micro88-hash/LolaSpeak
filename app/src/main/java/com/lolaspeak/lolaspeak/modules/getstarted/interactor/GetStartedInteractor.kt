package com.lolaspeak.lolaspeak.modules.getstarted.interactor

import com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class GetStartedInteractor : GetStartedInteractorInput, CoroutineScope {
    private var xi: ,
    private val internalAnalytics: InternalAnalyticsInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val paywallFetched: AtomicBoolean
    private val paywallService: PaywallServiceInput
    private val presenter: GetStartedPresenterInput
    private val remoteConfigService: RemoteConfigServiceInput
    private val videoIsReady: AtomicBoolean
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun GetStartedInteractor(presenter: GetStartedPresenterInput, remoteConfigService: RemoteConfigServiceInput, paywallService: PaywallServiceInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalytics: InternalAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        remoteConfigService = remoteConfigService
        paywallService = paywallService
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalytics = internalAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        paywallFetched = AtomicBoolean(false)
        videoIsReady = AtomicBoolean(false)
    }
    fun initialize(): Unit {
        launch(this, Dispatchers.getIO(), null, GetStartedInteractor$initialize$1(this, null), 2, null)
    }
    fun onVideoIsPlaying(): Unit {
        videoIsReady.set(true)
        if (paywallFetched.get()) {
        presenter.presentLoaderState(false)
    }
    fun requestOnboardingStart(): Unit {
        PaywallInfo.FreeTrialData annualFreeTrial
        PaywallInfo.FreeTrialData annualFreeTrial2
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val i: Int = 0
        val isSubscribed: Boolean = currentPaywallInfo != null ? currentPaywallInfo.getIsSubscribed() : false
        val currentPaywallInfo2: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val isAvailable: Boolean = (currentPaywallInfo2 == null || (annualFreeTrial2 = currentPaywallInfo2.getAnnualFreeTrial()) == null) ? false : annualFreeTrial2.isAvailable()
        val currentPaywallInfo3: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo3 != null && (annualFreeTrial = currentPaywallInfo3.getAnnualFreeTrial()) != null) {
        i = annualFreeTrial.getDays()
        presenter.presentShortOnboardingActivity(isSubscribed, isAvailable, i)
    }
    fun requestUserLoginModal(): Unit {
        mixpanelAnalytics.GET_STARTED_TAPPED_SIGN_IN()
        presenter.presentUserLoginModal()
    }
    fun trackCloseClicked(): Unit {
        mixpanelAnalytics.GET_STARTED_TAPPED_CLOSE()
    }
    fun trackGetStartedClicked(): Unit {
        mixpanelAnalytics.GET_STARTED_TAPPED_GET_STARTED()
    }
}
