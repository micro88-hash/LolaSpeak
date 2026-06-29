package com.lolaspeak.lolaspeak.modules.watchlist.presenter

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput
import java.lang.ref.WeakReference
class WatchListPresenter : WatchListPresenterInput {
    private var xi: ,
    fun WatchListPresenter(activity: WeakReference<WatchListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val watchListActivityInput: WatchListActivityInput = activity.get()
        if (watchListActivityInput != null) {
        watchListActivityInput.close()
    }
    fun presentPaywall(): Unit {
        val watchListActivityInput: WatchListActivityInput = activity.get()
        if (watchListActivityInput != null) {
        watchListActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val watchListActivityInput: WatchListActivityInput = activity.get()
        if (watchListActivityInput != null) {
        watchListActivityInput.displayWinbackOffer()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val watchListActivityInput: WatchListActivityInput = activity.get()
        if (watchListActivityInput != null) {
        watchListActivityInput.displayLoaderState(visible)
    }
    fun presentLockedGiftContentHint(): Unit {
        val watchListActivityInput: WatchListActivityInput = activity.get()
        if (watchListActivityInput != null) {
        watchListActivityInput.displayLockedGiftContentHint()
    }
    fun presentVideoList(watchPackItem: WatchPackItem): Unit {
        val watchListActivityInput: WatchListActivityInput = activity.get()
        if (watchListActivityInput != null) {
        watchListActivityInput.displayVideoList(watchPackItem)
    }
    fun presentTipsActivity(tipId: Int): Unit {
        val watchListActivityInput: WatchListActivityInput = activity.get()
        if (watchListActivityInput != null) {
        watchListActivityInput.displayTipsActivity(tipId)
    }
}
