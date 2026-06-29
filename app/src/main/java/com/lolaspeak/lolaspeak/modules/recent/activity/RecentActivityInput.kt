package com.lolaspeak.lolaspeak.modules.recent.activity

import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import java.util.List
interface RecentActivityInput {

    fun close(): Unit
    fun displayEpisodeInfo(episodeId: Int): Unit
    fun displayPaywall(): Unit
    fun displayPronunciation(packId: Int): Unit
    fun displayRecentItems(items: List<RecentActivityItem>): Unit
    fun displayTip(tipId: Int, tipsSource: TipsSource): Unit
    fun displayWinbackOffer(): Unit
    fun hideLoader(): Unit
}
