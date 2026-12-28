package com.lolaspeak.lolaspeak.modules.watch.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class WatchPresenter(
    private val fragment: WeakReference<WatchFragmentInput>
) : WatchPresenterInput {

    override fun presentPaywall(source: Source) {
        fragment.get()?.displayPaywall(source)
    }

    override fun presentLoaderState(visible: Boolean) {
        fragment.get()?.displayLoaderState(visible)
    }

    override fun presentWatchList(
        watchPackItems: List<WatchPackItem>,
        recommendedWatchVideos: List<RecommendedWatchVideo>
    ) {
        fragment.get()?.displayWatchList(watchPackItems, recommendedWatchVideos)
    }

    override fun presentWatchVideo(tipId: Int) {
        fragment.get()?.displayWatchVideo(tipId)
    }

    override fun presentWatchPack(watchPackId: Int) {
        fragment.get()?.displayWatchPack(watchPackId)
    }

    override fun presentYoutubeVideo(youtubeVideo: YoutubeVideo) {
        fragment.get()?.displayYoutubeVideo(youtubeVideo)
    }

    override fun presentYoutubePack() {
        fragment.get()?.displayYoutubePack()
    }

    override fun presentRecent() {
        fragment.get()?.displayRecent()
    }

    override fun presentInbox() {
        fragment.get()?.displayInbox()
    }

    override fun presentAchievement(achievement: AchievementItem) {
        fragment.get()?.displayAchievement(achievement)
    }

    override fun presentLockedGiftContentHint() {
        fragment.get()?.displayLockedGiftContentHint()
    }

    override fun presentStreakDayCompleted(streakProgress: StreakProgress) {
        fragment.get()?.displayStreakDayCompleted(streakProgress)
    }

    override fun presentProfile() {
        fragment.get()?.displayProfile()
    }

    override fun presentLeaderboardResult(data: LeaderboardResultData) {
        fragment.get()?.displayLeaderboardResult(data)
    }

    override fun presentGiftPurchaseScreen() {
        fragment.get()?.displayGiftPurchaseScreen()
    }
}
