package com.lolaspeak.lolaspeak.modules.watchlist.interactor

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo

interface WatchListInteractorInput {
    fun close()
    fun onResume()
    fun requestTipsActivity(watchPackItemVideo: WatchPackItemVideo)
}
