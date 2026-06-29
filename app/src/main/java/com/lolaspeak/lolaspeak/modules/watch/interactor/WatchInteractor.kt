package com.lolaspeak.lolaspeak.modules.watch.interactor

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.modules.watch.networking.WatchNetworkingInput
import com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.concurrent.CancellationException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class WatchInteractor : WatchInteractorInput, CoroutineScope {
    private var k: ,
    private var initializationJob: Job
    private var isInitialized: Boolean
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val leaderboardNetworking: LeaderboardNetworkingInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: WatchPresenterInput
    private val profileNetworking: ProfileNetworkingInput
    private val proxy: HttpProxyCacheServer
    private val watchNetworking: WatchNetworkingInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun WatchInteractor(presenter: WatchPresenterInput, localStorage: LocalStorageInput, proxy: HttpProxyCacheServer, watchNetworking: WatchNetworkingInput, profileNetworking: ProfileNetworkingInput, leaderboardNetworking: LeaderboardNetworkingInput, leaderboardMyXpService: LeaderboardMyXpServiceInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        localStorage = localStorage
        proxy = proxy
        watchNetworking = watchNetworking
        profileNetworking = profileNetworking
        leaderboardNetworking = leaderboardNetworking
        leaderboardMyXpService = leaderboardMyXpService
        mixpanelAnalytics = mixpanelAnalytics
    }
    fun onResume(): Unit {
        mixpanelAnalytics.WATCH_TAB_OPENED()
        initialize()
        checkXpChange()
        checkNewAchievements()
    }
    fun checkXpChange(): Unit {
        launch(this, Dispatchers.getIO(), null, WatchInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun checkNewAchievements(): Unit {
        launch(this, Dispatchers.getIO(), null, WatchInteractor$checkNewAchievements$1(this, null), 2, null)
    }
    fun initialize(): Unit {
        Job launch$default
        if (!isInitialized) {
        presenter.presentLoaderState(true)
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, WatchInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun requestInbox(): Unit {
        presenter.presentInbox()
    }
    fun requestRecommendedVideo(video: RecommendedWatchVideo): Unit {
        if (video.getAvailable()) {
        presenter.presentWatchVideo(video.getId())
        } else {
        presenter.presentPaywall(Source.WATCH)
    }
    fun requestProfile(): Unit {
        presenter.presentProfile()
    }
    fun requestPaywallFromBadge(): Unit {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }
    fun requestGiftPurchaseScreen(): Unit {
        presenter.presentGiftPurchaseScreen()
    }
    fun requestWatchVideo(watchPackItemVideo: WatchPackItemVideo): Unit {
        if (watchPackItemVideo.isAvailable()) {
        presenter.presentWatchVideo(watchPackItemVideo.getTipId())
        } else if (watchPackItemVideo.getType() == WatchPackItemType.GIFTS) {
        presenter.presentLockedGiftContentHint()
        } else {
        presenter.presentPaywall(Source.WATCH)
    }
    fun requestWatchPack(watchPackId: Int, watchPackName: String): Unit {
        mixpanelAnalytics.WATCH_PACK_OPENED(watchPackName)
        presenter.presentWatchPack(watchPackId)
    }
    fun requestYoutubeVideo(youtubeVideo: YoutubeVideo): Unit {
        presenter.presentYoutubeVideo(youtubeVideo)
    }
    fun requestYoutubePack(): Unit {
        presenter.presentYoutubePack()
    }
    fun requestRecent(): Unit {
        presenter.presentRecent()
    }
}
