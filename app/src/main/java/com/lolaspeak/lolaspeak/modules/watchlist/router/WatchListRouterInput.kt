package com.lolaspeak.lolaspeak.modules.watchlist.router

interface WatchListRouterInput {
    fun close()
    fun openPaywall()
    fun openWinbackOffer()
    fun openTipsActivity(tipId: Int)
    fun openLockedGiftContentHint()
}
