package com.lolaspeak.lolaspeak.modules.watch.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPacksData

class WatchNetworking(
    private val apiService: NetworkApiService
) : WatchNetworkingInput {

    override suspend fun getWatchPacks(): WatchPacksData? {
        return try {
            apiService.getWatchPacks()
        } catch (e: Exception) {
            null
        }
    }
}
