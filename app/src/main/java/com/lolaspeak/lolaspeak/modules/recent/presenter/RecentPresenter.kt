package com.lolaspeak.lolaspeak.modules.recent.presenter

import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import java.lang.ref.WeakReference

class RecentPresenter(
    private val activity: WeakReference<RecentActivityInput>
) : RecentPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun hideLoader() {
        activity.get()?.hideLoader()
    }

    override fun presentRecentItems(items: List<RecentActivityItem>) {
        activity.get()?.displayRecentItems(items)
    }

    override fun presentTip(tipId: Int, tipsSource: TipsSource) {
        activity.get()?.displayTip(tipId, tipsSource)
    }

    override fun presentPronunciation(packId: Int) {
        activity.get()?.displayPronunciation(packId)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }

    override fun presentEpisodeInfo(episodeId: Int) {
        activity.get()?.displayEpisodeInfo(episodeId)
    }
}
