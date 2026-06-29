package com.lolaspeak.lolaspeak.modules.giftactivation.interactor

import com.lolaspeak.lolaspeak.modules.giftactivation.networking.GiftActivationNetworkingInput
import com.lolaspeak.lolaspeak.modules.giftactivation.presenter.GiftActivationPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class GiftActivationInteractor : GiftActivationInteractorInput, CoroutineScope {
    private var xi: ,
    private var isLoading: AtomicBoolean
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: GiftActivationNetworkingInput
    private val presenter: GiftActivationPresenterInput
    private val remoteConfigService: RemoteConfigServiceInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun GiftActivationInteractor(presenter: GiftActivationPresenterInput, networking: GiftActivationNetworkingInput, remoteConfigService: RemoteConfigServiceInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        remoteConfigService = remoteConfigService
        mixpanelAnalytics = mixpanelAnalytics
        isLoading = AtomicBoolean(false)
    }
    fun close(): Unit {
        presenter.close()
    }
    fun requestCodeActivation(code: String): Unit {
        if (isLoading.get()) {
        return
        isLoading.set(true)
        presenter.presentApplyButtonState(true)
        launch(this, Dispatchers.getIO(), null, GiftActivationInteractor$requestCodeActivation$1(this, code, null), 2, null)
    }
    fun requestSuccessScreen(): Unit {
        presenter.presentSuccessScreen(remoteConfigService.getPaywallCongratulationUrl())
    }
    fun requestJourneyScreen(): Unit {
        presenter.presentJourneyScreen()
    }
}
