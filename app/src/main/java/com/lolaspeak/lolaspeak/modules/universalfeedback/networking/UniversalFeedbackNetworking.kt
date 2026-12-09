package com.lolaspeak.lolaspeak.modules.universalfeedback.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData

class UniversalFeedbackNetworking(
    private val apiService: BackendService
) : UniversalFeedbackNetworkingInput {

    override suspend fun sendFeedback(data: UniversalFeedbackRequestData) {
        try {
            apiService.sendUniversalFeedback(data)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
