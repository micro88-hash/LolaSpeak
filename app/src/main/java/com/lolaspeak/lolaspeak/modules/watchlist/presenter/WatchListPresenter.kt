package com.lolaspeak.lolaspeak.modules.watchlist.presenter

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput
import java.lang.ref.WeakReference

class WatchListPresenter(
    private val activity: WeakReference<WatchListActivityInput>
) : WatchListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentLockedGiftContentHint() {
        activity.get()?.displayLockedGiftContentHint()
    }

    override fun presentVideoList(watchPackItem: WatchPackItem) {
        activity.get()?.displayVideoList(watchPackItem)
    }

    override fun presentTipsActivity(tipId: Int) {
        activity.get()?.displayTipsActivity(tipId)
    }
}
