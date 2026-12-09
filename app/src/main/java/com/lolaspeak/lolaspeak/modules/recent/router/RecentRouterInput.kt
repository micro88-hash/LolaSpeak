package com.lolaspeak.lolaspeak.modules.recent.router

import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource

interface RecentRouterInput {

    fun close()

    fun openEpisodeInfo(episodeId: Int)

    fun openTip(tipId: Int, tipsSource: TipsSource)

    fun openPronunciation(packId: Int)

    fun openPaywall()

    fun openWinbackOffer()
}
