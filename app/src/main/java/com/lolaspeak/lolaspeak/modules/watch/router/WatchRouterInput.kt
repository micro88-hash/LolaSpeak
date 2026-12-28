package com.lolaspeak.lolaspeak.modules.watch.router

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface WatchRouterInput {
    fun openPaywall(source: Source)
    fun openWatchVideo(tipId: Int)
    fun openWatchPack(watchPackId: Int)
    fun openYoutubeVideo(youtubeVideo: YoutubeVideo)
    fun openYoutubePack()
    fun openRecent()
    fun openInbox()
    fun openAchievement(achievement: AchievementItem)
    fun openStreakDayCompleted(streakProgress: StreakProgress)
    fun openLockedGiftContentHint()
    fun openProfile()
    fun openLeaderboardResult(data: LeaderboardResultData)
    fun openGiftPurchaseScreen()
}
