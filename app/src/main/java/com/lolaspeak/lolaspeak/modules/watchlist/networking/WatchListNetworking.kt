package com.lolaspeak.lolaspeak.modules.watchlist.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPackData

class WatchListNetworking(
    private val apiService: BackendService
) : WatchListNetworkingInput {

    override suspend fun getWatchPack(packId: Int): WatchPackData? {
        return try {
            apiService.getWatchPackById(packId)
        } catch (_: Exception) {
            null
        }
    }
}
