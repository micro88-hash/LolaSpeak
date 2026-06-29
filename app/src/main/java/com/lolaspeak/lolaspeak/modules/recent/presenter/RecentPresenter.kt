package com.lolaspeak.lolaspeak.modules.recent.presenter

import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import java.lang.ref.WeakReference
import java.util.List
class RecentPresenter : RecentPresenterInput {
    private var xi: ,
    fun RecentPresenter(activity: WeakReference<RecentActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val recentActivityInput: RecentActivityInput = activity.get()
        if (recentActivityInput != null) {
        recentActivityInput.close()
    }
    fun hideLoader(): Unit {
        val recentActivityInput: RecentActivityInput = activity.get()
        if (recentActivityInput != null) {
        recentActivityInput.hideLoader()
    }
    fun presentRecentItems(items: List<RecentActivityItem>): Unit {
        val recentActivityInput: RecentActivityInput = activity.get()
        if (recentActivityInput != null) {
        recentActivityInput.displayRecentItems(items)
    }
    fun presentTip(tipId: Int, tipsSource: TipsSource): Unit {
        val recentActivityInput: RecentActivityInput = activity.get()
        if (recentActivityInput != null) {
        recentActivityInput.displayTip(tipId, tipsSource)
    }
    fun presentPronunciation(packId: Int): Unit {
        val recentActivityInput: RecentActivityInput = activity.get()
        if (recentActivityInput != null) {
        recentActivityInput.displayPronunciation(packId)
    }
    fun presentPaywall(): Unit {
        val recentActivityInput: RecentActivityInput = activity.get()
        if (recentActivityInput != null) {
        recentActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val recentActivityInput: RecentActivityInput = activity.get()
        if (recentActivityInput != null) {
        recentActivityInput.displayWinbackOffer()
    }
    fun presentEpisodeInfo(episodeId: Int): Unit {
        val recentActivityInput: RecentActivityInput = activity.get()
        if (recentActivityInput != null) {
        recentActivityInput.displayEpisodeInfo(episodeId)
    }
}
