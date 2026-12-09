package com.lolaspeak.lolaspeak.modules.recent.networking

import com.lolaspeak.lolaspeak.networking.model.recent.RecentData

interface RecentNetworkingInput {

    suspend fun fetchRecentData(): RecentData?
}
