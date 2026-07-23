package com.lolaspeak.lolaspeak.modules.watchlist.interactor

import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.modules.watchlist.networking.WatchListNetworkingInput
import com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import kotlin.math.roundToInt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WatchListInteractor(
    private val presenter: WatchListPresenterInput,
    private val watchListNetworking: WatchListNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val watchPackId: Int
) : WatchListInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val watchPackData = watchListNetworking.getWatchPack(watchPackId)
            if (watchPackData != null) {
                val coverShape = WatchPackItem.parseItemCoverShape(watchPackData.coverShape)
                val itemType = WatchPackItem.parseItemType(watchPackData.meta.toString())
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
                        type = itemType
                    )
                }
                val watchPackItem = WatchPackItem(
                    id = watchPackData.id,
                    name = watchPackData.title,
                    coverShape = coverShape,
                    isWholeCollection = watchPackData.isWholeCollection,
                    videos = videos,
                    completedCount = watchPackData.completedCount,
                    totalCount = watchPackData.totalCount,
                    type = itemType
                )
                withContext(Dispatchers.Main) {
                    presenter.presentVideoList(watchPackItem)
                    presenter.presentLoaderState(false)
                }
            } else {
                close()
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun onResume() {
        initialize()
        checkXpChange()
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    override fun requestTipsActivity(watchPackItemVideo: WatchPackItemVideo) {
        if (watchPackItemVideo.isAvailable) {
            presenter.presentTipsActivity(watchPackItemVideo.tipId)
            return
        }
        if (watchPackItemVideo.type == WatchPackItemType.GIFTS) {
            presenter.presentLockedGiftContentHint()
            return
        }
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType != null && paywallType != PaywallType.NONE) {
            if (paywallType == PaywallType.WINBACK_OFFER) {
                presenter.presentWinbackOffer()
                return
            }
            presenter.presentPaywall()
        }
    }
}
