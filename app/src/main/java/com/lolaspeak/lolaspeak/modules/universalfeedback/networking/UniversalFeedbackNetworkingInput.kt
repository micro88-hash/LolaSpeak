package com.lolaspeak.lolaspeak.modules.universalfeedback.networking

import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData
import kotlin.Unit
import kotlin.coroutines.Continuation
interface UniversalFeedbackNetworkingInput {

    suspend fun sendFeedback(universalFeedbackRequestData: UniversalFeedbackRequestData): Any
}
