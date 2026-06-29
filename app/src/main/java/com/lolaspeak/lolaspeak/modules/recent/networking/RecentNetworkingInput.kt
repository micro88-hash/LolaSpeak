package com.lolaspeak.lolaspeak.modules.recent.networking

import com.lolaspeak.lolaspeak.networking.model.recent.RecentData
import kotlin.coroutines.Continuation
interface RecentNetworkingInput {

    suspend fun fetchRecentData(): Any
}
