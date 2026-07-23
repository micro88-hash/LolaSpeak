package com.lolaspeak.lolaspeak.modules.main.networking

import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse

interface MainNetworkingInput {
    suspend fun healthCheck(): HealthCheckResponse?
    suspend fun prepareUnspeakable()
    suspend fun getShowWinbackOffer(): Boolean
}
