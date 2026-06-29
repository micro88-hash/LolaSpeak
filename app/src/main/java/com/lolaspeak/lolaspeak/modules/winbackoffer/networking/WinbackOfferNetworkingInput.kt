package com.lolaspeak.lolaspeak.modules.winbackoffer.networking

import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData
import kotlin.Unit
import kotlin.coroutines.Continuation
interface WinbackOfferNetworkingInput {

    suspend fun sendSubscriptionCancellationFeedback(cancelSubscriptionFeedbackData: CancelSubscriptionFeedbackData): Any
}
