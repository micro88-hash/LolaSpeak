package com.lolaspeak.lolaspeak.modules.watchlist.networking

import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPackData

interface WatchListNetworkingInput {
    suspend fun getWatchPack(packId: Int): WatchPackData?
}
