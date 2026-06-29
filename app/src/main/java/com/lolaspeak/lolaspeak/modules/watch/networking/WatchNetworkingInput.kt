package com.lolaspeak.lolaspeak.modules.watch.networking

import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPacksData
import kotlin.coroutines.Continuation
interface WatchNetworkingInput {

    suspend fun getWatchPacks(): Any
}
