package com.lolaspeak.lolaspeak.modules.watch.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.List
class WatchPresenter : WatchPresenterInput {
    private var k: ,
    fun WatchPresenter(fragment: WeakReference<WatchFragmentInput>): public {
        fragment = fragment
    }
    fun presentPaywall(source: Source): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayPaywall(source)
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayLoaderState(visible)
    }
    fun presentWatchList(watchPackItems: List<WatchPackItem>, recommendedWatchVideos: List<RecommendedWatchVideo>): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayWatchList(watchPackItems, recommendedWatchVideos)
    }
    fun presentWatchVideo(tipId: Int): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayWatchVideo(tipId)
    }
    fun presentWatchPack(watchPackId: Int): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayWatchPack(watchPackId)
    }
    fun presentYoutubeVideo(youtubeVideo: YoutubeVideo): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayYoutubeVideo(youtubeVideo)
    }
    fun presentYoutubePack(): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayYoutubePack()
    }
    fun presentRecent(): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayRecent()
    }
    fun presentInbox(): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayInbox()
    }
    fun presentAchievement(achievement: AchievementItem): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayAchievement(achievement)
    }
    fun presentLockedGiftContentHint(): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayLockedGiftContentHint()
    }
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayStreakDayCompleted(streakProgress)
    }
    fun presentProfile(): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayProfile()
    }
    fun presentLeaderboardResult(data: LeaderboardResultData): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayLeaderboardResult(data)
    }
    fun presentGiftPurchaseScreen(): Unit {
        val watchFragmentInput: WatchFragmentInput = fragment.get()
        if (watchFragmentInput != null) {
        watchFragmentInput.displayGiftPurchaseScreen()
    }
}
