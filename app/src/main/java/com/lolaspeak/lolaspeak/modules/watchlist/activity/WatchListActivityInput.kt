package com.lolaspeak.lolaspeak.modules.watchlist.activity

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
interface WatchListActivityInput {

    fun close(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayLockedGiftContentHint(): Unit
    fun displayPaywall(): Unit
    fun displayTipsActivity(tipId: Int): Unit
    fun displayVideoList(watchPackItem: WatchPackItem): Unit
    fun displayWinbackOffer(): Unit
}
