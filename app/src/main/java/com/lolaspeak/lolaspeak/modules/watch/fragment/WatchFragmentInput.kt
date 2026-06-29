package com.lolaspeak.lolaspeak.modules.watch.fragment

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
interface WatchFragmentInput {

    fun displayAchievement(achievement: AchievementItem): Unit
    fun displayGiftPurchaseScreen(): Unit
    fun displayInbox(): Unit
    fun displayLeaderboardResult(data: LeaderboardResultData): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayLockedGiftContentHint(): Unit
    fun displayPaywall(source: Source): Unit
    fun displayProfile(): Unit
    fun displayRecent(): Unit
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun displayWatchList(watchPackItems: List<WatchPackItem>, recommendedWatchVideos: List<RecommendedWatchVideo>): Unit
    fun displayWatchPack(watchPackId: Int): Unit
    fun displayWatchVideo(tipId: Int): Unit
    fun displayYoutubePack(): Unit
    fun displayYoutubeVideo(youtubeVideo: YoutubeVideo): Unit
    fun scrollToTop(): Unit
}
