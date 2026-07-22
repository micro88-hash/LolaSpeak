package com.lolaspeak.lolaspeak.modules.recent.presenter

import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource

interface RecentPresenterInput {

    fun close()

    fun hideLoader()

    fun presentRecentItems(items: List<RecentActivityItem>)

    fun presentEpisodeInfo(episodeId: Int)

    fun presentTip(tipId: Int, tipsSource: TipsSource)

    fun presentPronunciation(packId: Int)

    fun presentPaywall()

    fun presentWinbackOffer()
}
