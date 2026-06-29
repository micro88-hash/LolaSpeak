package com.lolaspeak.lolaspeak.modules.recent.router

import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
interface RecentRouterInput {

    fun close(): Unit
    fun openEpisodeInfo(episodeId: Int): Unit
    fun openPaywall(): Unit
    fun openPronunciation(packId: Int): Unit
    fun openTip(tipId: Int, tipsSource: TipsSource): Unit
    fun openWinbackOffer(): Unit
}
