package com.lolaspeak.lolaspeak.modules.watch.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
interface WatchPresenterInput {

    fun presentAchievement(achievement: AchievementItem): Unit
    fun presentGiftPurchaseScreen(): Unit
    fun presentInbox(): Unit
    fun presentLeaderboardResult(data: LeaderboardResultData): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentLockedGiftContentHint(): Unit
    fun presentPaywall(source: Source): Unit
    fun presentProfile(): Unit
    fun presentRecent(): Unit
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun presentWatchList(watchPackItems: List<WatchPackItem>, recommendedWatchVideos: List<RecommendedWatchVideo>): Unit
    fun presentWatchPack(watchPackId: Int): Unit
    fun presentWatchVideo(tipId: Int): Unit
    fun presentYoutubePack(): Unit
    fun presentYoutubeVideo(youtubeVideo: YoutubeVideo): Unit
}
