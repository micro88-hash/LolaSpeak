package com.lolaspeak.lolaspeak.modules.watchlist.networking

import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPackData
import kotlin.coroutines.Continuation
interface WatchListNetworkingInput {

    suspend fun getWatchPack(i: Int): Any
}
