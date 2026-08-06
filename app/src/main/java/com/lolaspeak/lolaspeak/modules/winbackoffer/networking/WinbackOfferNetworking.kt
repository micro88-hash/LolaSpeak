package com.lolaspeak.lolaspeak.modules.winbackoffer.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData

class WinbackOfferNetworking(
    private val apiService: BackendService
) : WinbackOfferNetworkingInput {

    override suspend fun sendSubscriptionCancellationFeedback(data: CancelSubscriptionFeedbackData) {
        try {
            apiService.sendSubscriptionCancellationFeedback(data)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
