package com.lolaspeak.lolaspeak.modules.main.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import java.time.ZonedDateTime

class MainNetworking(
    private val apiService: BackendService
) : MainNetworkingInput {

    override suspend fun healthCheck(): HealthCheckResponse? {
        return try {
            val secsFromGmt = ZonedDateTime.now().offset.totalSeconds
            apiService.healthCheck(secsFromGmt)
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun prepareUnspeakable() {
        try {
            apiService.prepareUnspeakable()
        } catch (_: Exception) {
        }
    }

    override suspend fun getShowWinbackOffer(): Boolean {
        return try {
            apiService.getSubscriptionCancellationState().state
        } catch (_: Exception) {
            false
        }
    }
}
