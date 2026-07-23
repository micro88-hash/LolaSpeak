package com.lolaspeak.lolaspeak.modules.watch.interactor

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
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
import kotlin.math.roundToInt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WatchInteractor(
    private val presenter: WatchPresenterInput,
    private val localStorage: LocalStorageInput,
    private val proxy: HttpProxyCacheServer,
    private val watchNetworking: WatchNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : WatchInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null
    private var isInitialized = false

    override fun onResume() {
        mixpanelAnalytics.WATCH_TAB_OPENED()
        initialize()
        checkXpChange()
        checkNewAchievements()
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgressDeferred = async {
                profileNetworking.getAchievementsProgress()
            }
            val leaderboardResultDeferred = async {
                leaderboardNetworking.checkLeaderboardResult()
            }
            val achievementsProgress = achievementsProgressDeferred.await()
            val leaderboardResult = leaderboardResultDeferred.await()
            if (achievementsProgress != null) {
                val earnedAwards = achievementsProgress.completed.map { AchievementItem(it) }
                withContext(Dispatchers.Main) {
                    achievementsProgress.currentStreak?.let {
                        presenter.presentStreakDayCompleted(it)
                    }
                    for (achievementItem in earnedAwards) {
                        presenter.presentAchievement(achievementItem)
                        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                            Source.WATCH,
                            achievementItem.kind,
                            achievementItem.level
                        )
                    }
                }
            }
            val resultData = leaderboardResult?.data
            if (resultData != null) {
                presenter.presentLeaderboardResult(LeaderboardResultData(resultData))
            }
        }
    }

    override fun initialize() {
        if (!isInitialized) {
            presenter.presentLoaderState(true)
        }
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val watchPacksData = watchNetworking.getWatchPacks() ?: return@launch
            isInitialized = true
            val watchPackItems = mutableListOf<WatchPackItem>()
            for (watchPackData in watchPacksData.watchPacks) {
                val coverShape = WatchPackItem.parseItemCoverShape(watchPackData.coverShape)
                val type = WatchPackItem.parseItemType(watchPackData.meta.toString())
                val videos = watchPackData.items.map { preview ->
                    WatchPackItemVideo(
                        tipId = preview.id,
                        packId = watchPackData.id,
                        name = preview.name,
                        coverImage = preview.coverImage ?: "",
                        coverShape = coverShape,
                        duration = UIHelper.formatSecondsTo_mm_ss(preview.duration.roundToInt()),
                        isCompleted = preview.status == "COMPLETED",
                        isViewed = preview.status == "VIEWED" || preview.status == "COMPLETED",
                        isAvailable = preview.available,
                        type = type
                    )
                }
                watchPackItems.add(
                    WatchPackItem(
                        id = watchPackData.id,
                        name = watchPackData.title,
                        coverShape = coverShape,
                        isWholeCollection = watchPackData.isWholeCollection,
                        videos = videos,
                        completedCount = watchPackData.completedCount,
                        totalCount = watchPackData.totalCount,
                        type = type
                    )
                )
            }
            for (video in watchPacksData.recommendedVideos) {
                val coverVideo = video.coverVideo
                if (!coverVideo.isNullOrEmpty()) {
                    video.coverVideo = proxy.getProxyUrl(coverVideo)
                }
            }
            val youtubeVideo = watchPacksData.youtubeVideos.firstOrNull()
            if (youtubeVideo != null) {
                val youtubeItem = WatchPackItem(youtubeVideo, watchPacksData.youtubeVideosCount)
                if (watchPackItems.size > 1) {
                    watchPackItems.add(1, youtubeItem)
                } else {
                    watchPackItems.add(youtubeItem)
                }
            }
            withContext(Dispatchers.Main) {
                presenter.presentWatchList(watchPackItems, watchPacksData.recommendedVideos)
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun requestInbox() {
        presenter.presentInbox()
    }

    override fun requestRecommendedVideo(video: RecommendedWatchVideo) {
        if (video.available) {
            presenter.presentWatchVideo(video.id)
        } else {
            presenter.presentPaywall(Source.WATCH)
        }
    }

    override fun requestProfile() {
        presenter.presentProfile()
    }

    override fun requestPaywallFromBadge() {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }

    override fun requestGiftPurchaseScreen() {
        presenter.presentGiftPurchaseScreen()
    }

    override fun requestWatchVideo(watchPackItemVideo: WatchPackItemVideo) {
        if (watchPackItemVideo.isAvailable) {
            presenter.presentWatchVideo(watchPackItemVideo.tipId)
        } else if (watchPackItemVideo.type == WatchPackItemType.GIFTS) {
            presenter.presentLockedGiftContentHint()
        } else {
            presenter.presentPaywall(Source.WATCH)
        }
    }

    override fun requestWatchPack(watchPackId: Int, watchPackName: String) {
        mixpanelAnalytics.WATCH_PACK_OPENED(watchPackName)
        presenter.presentWatchPack(watchPackId)
    }

    override fun requestYoutubeVideo(youtubeVideo: YoutubeVideo) {
        presenter.presentYoutubeVideo(youtubeVideo)
    }

    override fun requestYoutubePack() {
        presenter.presentYoutubePack()
    }

    override fun requestRecent() {
        presenter.presentRecent()
    }
}
