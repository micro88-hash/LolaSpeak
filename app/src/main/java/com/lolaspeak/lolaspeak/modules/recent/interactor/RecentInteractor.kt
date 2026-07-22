package com.lolaspeak.lolaspeak.modules.recent.interactor

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityKind
import com.lolaspeak.lolaspeak.modules.recent.model.RecentPeriodKind
import com.lolaspeak.lolaspeak.modules.recent.networking.RecentNetworkingInput
import com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.networking.model.recent.RecentData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RecentInteractor(
    private val presenter: RecentPresenterInput,
    private val recentNetworking: RecentNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val paywallService: PaywallServiceInput
) : RecentInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null

    override fun initialize() {
        mixpanelAnalytics.RECENT_VIEW()
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val recentData = recentNetworking.fetchRecentData()
            if (recentData != null) {
                val recentActivityItems = getRecentActivityItems(recentData)
                withContext(Dispatchers.Main) {
                    presenter.presentRecentItems(recentActivityItems)
                }
            }
            withContext(Dispatchers.Main) {
                presenter.hideLoader()
            }
        }
    }

    override fun requestRecentItem(item: RecentActivityItem) {
        if (item.available) {
            when (item.kind) {
                RecentActivityKind.TIP -> openTip(item, TipsSource.TIP)
                RecentActivityKind.WATCH_VIDEO -> openTip(item, TipsSource.WATCH_VIDEO)
                RecentActivityKind.JOURNEY_VIDEO -> openTip(item, TipsSource.JOURNEY_VIDEO)
                RecentActivityKind.INBOX_VIDEO -> openTip(item, TipsSource.INBOX_VIDEO)
                RecentActivityKind.EPISODE -> openEpisodeInfo(item)
                RecentActivityKind.SPEAK_PRONUNCIATION_PACK -> openPronunciation(item)
                RecentActivityKind.JOURNEY_PRONUNCIATION_PACK -> openPronunciation(item)
                else -> Unit
            }
        } else {
            val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
            if (paywallType != null) {
                if (paywallType != PaywallType.NONE) {
                    if (paywallType == PaywallType.WINBACK_OFFER) {
                        presenter.presentWinbackOffer()
                    } else {
                        presenter.presentPaywall()
                    }
                }
            }
        }
    }

    private fun openPronunciation(item: RecentActivityItem) {
        presenter.presentPronunciation(item.id)
    }

    private fun openTip(item: RecentActivityItem, tipsSource: TipsSource) {
        presenter.presentTip(item.id, tipsSource)
    }

    private fun openEpisodeInfo(item: RecentActivityItem) {
        presenter.presentEpisodeInfo(item.id)
    }

    private fun getRecentActivityItems(recentData: RecentData): List<RecentActivityItem> {
        val items = ArrayList<RecentActivityItem>()
        for (recentPeriod in recentData.data) {
            items.add(
                RecentActivityItem(
                    isDateItem = true,
                    dateGroup = RecentPeriodKind.fromDbName(recentPeriod.type)
                )
            )
            for (recentItem in recentPeriod.data) {
                val activityItem = RecentActivityItem(
                    id = recentItem.itemId,
                    kind = RecentActivityKind.fromDbName(recentItem.kindOfRecent),
                    available = recentItem.available
                )
                when (activityItem.kind) {
                    RecentActivityKind.TIP,
                    RecentActivityKind.WATCH_VIDEO,
                    RecentActivityKind.INBOX_VIDEO,
                    RecentActivityKind.EPISODE -> {
                        activityItem.name = recentItem.title
                        activityItem.header = recentItem.secondaryTitle
                        activityItem.imageUrl = recentItem.cover
                    }
                    RecentActivityKind.JOURNEY_VIDEO -> {
                        activityItem.name = recentItem.title
                        activityItem.headerResId = R.string.screen_recent_rubric_journey_label
                        activityItem.imageUrl = recentItem.cover
                    }
                    RecentActivityKind.SPEAK_PRONUNCIATION_PACK -> {
                        activityItem.name = recentItem.title
                        activityItem.headerResId = R.string.screen_recent_rubric_speak_label
                        activityItem.imageUrl = recentItem.cover
                    }
                    RecentActivityKind.JOURNEY_PRONUNCIATION_PACK -> {
                        activityItem.name = recentItem.title
                        activityItem.headerResId = R.string.screen_recent_rubric_journey_label
                        activityItem.imageUrl = recentItem.cover
                    }
                    else -> Unit
                }
                items.add(activityItem)
            }
        }
        return items
    }

    override fun close() {
        presenter.close()
    }
}
