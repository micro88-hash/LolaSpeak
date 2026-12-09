package com.lolaspeak.lolaspeak.modules.watchlist.presenter

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem

interface WatchListPresenterInput {
    fun close()
    fun presentPaywall()
    fun presentWinbackOffer()
    fun presentVideoList(watchPackItem: WatchPackItem)
    fun presentTipsActivity(tipId: Int)
    fun presentLoaderState(visible: Boolean)
    fun presentLockedGiftContentHint()
}
