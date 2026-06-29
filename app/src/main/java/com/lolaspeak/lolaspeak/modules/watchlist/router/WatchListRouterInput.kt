package com.lolaspeak.lolaspeak.modules.watchlist.router



interface WatchListRouterInput {

    fun close(): Unit
    fun openLockedGiftContentHint(): Unit
    fun openPaywall(): Unit
    fun openTipsActivity(tipId: Int): Unit
    fun openWinbackOffer(): Unit
}
