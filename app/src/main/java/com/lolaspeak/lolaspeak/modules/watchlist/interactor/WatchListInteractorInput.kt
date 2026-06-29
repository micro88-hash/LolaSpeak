package com.lolaspeak.lolaspeak.modules.watchlist.interactor

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
interface WatchListInteractorInput {

    fun close(): Unit
    fun onResume(): Unit
    fun requestTipsActivity(watchPackItemVideo: WatchPackItemVideo): Unit
}
