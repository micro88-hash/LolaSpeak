package com.lolaspeak.lolaspeak.modules.watchlist.interactor

import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.modules.watchlist.networking.WatchListNetworkingInput
import com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import java.util.concurrent.CancellationException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class WatchListInteractor : WatchListInteractorInput, CoroutineScope {
    private var xi: ,
    private var initializationJob: Job
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val paywallService: PaywallServiceInput
    private val presenter: WatchListPresenterInput
    private val watchListNetworking: WatchListNetworkingInput
    private val watchPackId: Int
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun WatchListInteractor(presenter: WatchListPresenterInput, watchListNetworking: WatchListNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput, paywallService: PaywallServiceInput, leaderboardMyXpService: LeaderboardMyXpServiceInput, i: Int): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        watchListNetworking = watchListNetworking
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        paywallService = paywallService
        leaderboardMyXpService = leaderboardMyXpService
        watchPackId = i
    }
    fun initialize(): Unit {
        Job launch$default
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, WatchListInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun close(): Unit {
        presenter.close()
    }
    fun onResume(): Unit {
        initialize()
        checkXpChange()
    }
    fun checkXpChange(): Unit {
        launch(this, Dispatchers.getIO(), null, WatchListInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun requestTipsActivity(watchPackItemVideo: WatchPackItemVideo): Unit {
        if (watchPackItemVideo.isAvailable()) {
        presenter.presentTipsActivity(watchPackItemVideo.getTipId())
        return
        if (watchPackItemVideo.getType() == WatchPackItemType.GIFTS) {
        presenter.presentLockedGiftContentHint()
        return
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        if (paywallType == null || paywallType == PaywallType.NONE) {
        return
        if (paywallType == PaywallType.WINBACK_OFFER) {
        presenter.presentWinbackOffer()
        } else {
        presenter.presentPaywall()
    }
}
