package com.lolaspeak.lolaspeak.modules.watch.interactor

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo

interface WatchInteractorInput {
    fun onResume()
    fun initialize()
    fun requestInbox()
    fun requestRecommendedVideo(video: RecommendedWatchVideo)
    fun requestProfile()
    fun requestPaywallFromBadge()
    fun requestGiftPurchaseScreen()
    fun requestWatchVideo(watchPackItemVideo: WatchPackItemVideo)
    fun requestWatchPack(watchPackId: Int, watchPackName: String)
    fun requestYoutubeVideo(youtubeVideo: YoutubeVideo)
    fun requestYoutubePack()
    fun requestRecent()
}
