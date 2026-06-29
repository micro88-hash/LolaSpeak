package com.lolaspeak.lolaspeak.modules.watchlist.presenter

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
interface WatchListPresenterInput {

    fun close(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentLockedGiftContentHint(): Unit
    fun presentPaywall(): Unit
    fun presentTipsActivity(tipId: Int): Unit
    fun presentVideoList(watchPackItem: WatchPackItem): Unit
    fun presentWinbackOffer(): Unit
}
