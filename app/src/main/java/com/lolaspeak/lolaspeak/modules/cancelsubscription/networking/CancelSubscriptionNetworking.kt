package com.lolaspeak.lolaspeak.modules.cancelsubscription.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData

class CancelSubscriptionNetworking(
    private val apiService: NetworkApiService
) : CancelSubscriptionNetworkingInput {

    override suspend fun sendSubscriptionCancellationFeedback(data: CancelSubscriptionFeedbackData) {
        try {
            apiService.sendSubscriptionCancellationFeedback(data)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
