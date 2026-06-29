package com.lolaspeak.lolaspeak.modules.cancelsubscription.networking

import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData
import kotlin.Unit
import kotlin.coroutines.Continuation
interface CancelSubscriptionNetworkingInput {

    suspend fun sendSubscriptionCancellationFeedback(cancelSubscriptionFeedbackData: CancelSubscriptionFeedbackData): Any
}
