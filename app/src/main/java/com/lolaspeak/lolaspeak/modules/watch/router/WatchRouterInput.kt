package com.lolaspeak.lolaspeak.modules.watch.router

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface WatchRouterInput {

    fun openAchievement(achievement: AchievementItem): Unit
    fun openGiftPurchaseScreen(): Unit
    fun openInbox(): Unit
    fun openLeaderboardResult(data: LeaderboardResultData): Unit
    fun openLockedGiftContentHint(): Unit
    fun openPaywall(source: Source): Unit
    fun openProfile(): Unit
    fun openRecent(): Unit
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun openWatchPack(watchPackId: Int): Unit
    fun openWatchVideo(tipId: Int): Unit
    fun openYoutubePack(): Unit
    fun openYoutubeVideo(youtubeVideo: YoutubeVideo): Unit
}
