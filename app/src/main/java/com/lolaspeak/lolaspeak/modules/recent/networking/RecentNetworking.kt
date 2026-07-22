package com.lolaspeak.lolaspeak.modules.recent.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.recent.RecentData

class RecentNetworking(
    private val apiService: NetworkApiService
) : RecentNetworkingInput {

    override suspend fun fetchRecentData(): RecentData? {
        return try {
            apiService.getRecent()
        } catch (e: Exception) {
            null
        }
    }
}
