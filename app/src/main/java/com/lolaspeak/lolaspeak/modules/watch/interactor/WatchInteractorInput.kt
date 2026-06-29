package com.lolaspeak.lolaspeak.modules.watch.interactor

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
interface WatchInteractorInput {

    fun initialize(): Unit
    fun onResume(): Unit
    fun requestGiftPurchaseScreen(): Unit
    fun requestInbox(): Unit
    fun requestPaywallFromBadge(): Unit
    fun requestProfile(): Unit
    fun requestRecent(): Unit
    fun requestRecommendedVideo(video: RecommendedWatchVideo): Unit
    fun requestWatchPack(watchPackId: Int, watchPackName: String): Unit
    fun requestWatchVideo(watchPackItemVideo: WatchPackItemVideo): Unit
    fun requestYoutubePack(): Unit
    fun requestYoutubeVideo(youtubeVideo: YoutubeVideo): Unit
}
