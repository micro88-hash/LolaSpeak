package com.lolaspeak.lolaspeak.modules.watchlist.activity

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem

interface WatchListActivityInput {
    fun close()
    fun displayPaywall()
    fun displayWinbackOffer()
    fun displayVideoList(watchPackItem: WatchPackItem)
    fun displayTipsActivity(tipId: Int)
    fun displayLoaderState(visible: Boolean)
    fun displayLockedGiftContentHint()
}
