package com.lolaspeak.lolaspeak.modules.winbackoffer.networking

import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData

interface WinbackOfferNetworkingInput {
    suspend fun sendSubscriptionCancellationFeedback(data: CancelSubscriptionFeedbackData)
}
