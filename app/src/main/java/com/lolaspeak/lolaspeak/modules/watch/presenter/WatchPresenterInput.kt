package com.lolaspeak.lolaspeak.modules.watch.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface WatchPresenterInput {
    fun presentPaywall(source: Source)
    fun presentLoaderState(visible: Boolean)
    fun presentWatchList(
        watchPackItems: List<WatchPackItem>,
        recommendedWatchVideos: List<RecommendedWatchVideo>
    )
    fun presentWatchVideo(tipId: Int)
    fun presentWatchPack(watchPackId: Int)
    fun presentYoutubeVideo(youtubeVideo: YoutubeVideo)
    fun presentYoutubePack()
    fun presentRecent()
    fun presentInbox()
    fun presentAchievement(achievement: AchievementItem)
    fun presentLockedGiftContentHint()
    fun presentStreakDayCompleted(streakProgress: StreakProgress)
    fun presentProfile()
    fun presentLeaderboardResult(data: LeaderboardResultData)
    fun presentGiftPurchaseScreen()
}
