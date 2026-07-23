package com.lolaspeak.lolaspeak.modules.winbackoffer.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData

class WinbackOfferNetworking(
    private val apiService: NetworkApiService
) : WinbackOfferNetworkingInput {

    override suspend fun sendSubscriptionCancellationFeedback(data: CancelSubscriptionFeedbackData) {
        try {
            apiService.sendSubscriptionCancellationFeedback(data)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
