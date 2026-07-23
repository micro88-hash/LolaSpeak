package com.lolaspeak.lolaspeak.modules.watch.fragment

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface WatchFragmentInput {
    fun displayLoaderState(visible: Boolean)
    fun displayWatchList(
        watchPackItems: List<WatchPackItem>,
        recommendedWatchVideos: List<RecommendedWatchVideo>
    )
    fun displayWatchVideo(tipId: Int)
    fun displayWatchPack(watchPackId: Int)
    fun displayYoutubeVideo(youtubeVideo: YoutubeVideo)
    fun displayYoutubePack()
    fun displayRecent()
    fun displayInbox()
    fun displayAchievement(achievement: AchievementItem)
    fun displayLockedGiftContentHint()
    fun displayStreakDayCompleted(streakProgress: StreakProgress)
    fun scrollToTop()
    fun displayProfile()
    fun displayLeaderboardResult(data: LeaderboardResultData)
    fun displayGiftPurchaseScreen()
    fun displayPaywall(source: Source)
}
