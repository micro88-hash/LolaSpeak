package com.lolaspeak.lolaspeak.modules.watch.networking

import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPacksData

interface WatchNetworkingInput {
    suspend fun getWatchPacks(): WatchPacksData?
}
