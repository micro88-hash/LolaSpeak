package com.lolaspeak.lolaspeak.modules.recent.presenter

import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import java.util.List
interface RecentPresenterInput {

    fun close(): Unit
    fun hideLoader(): Unit
    fun presentEpisodeInfo(episodeId: Int): Unit
    fun presentPaywall(): Unit
    fun presentPronunciation(packId: Int): Unit
    fun presentRecentItems(items: List<RecentActivityItem>): Unit
    fun presentTip(tipId: Int, tipsSource: TipsSource): Unit
    fun presentWinbackOffer(): Unit
}
