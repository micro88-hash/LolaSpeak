package com.lolaspeak.lolaspeak.modules.main.networking

import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import kotlin.Unit
import kotlin.coroutines.Continuation
interface MainNetworkingInput {

    suspend fun getShowWinbackOffer(): Any
    suspend fun healthCheck(): Any
    suspend fun prepareUnspeakable(): Any
}
