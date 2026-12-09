package com.lolaspeak.lolaspeak.modules.faqlist.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse

class FaqListNetworking(
    private val apiService: BackendService
) : FaqListNetworkingInput {

    override suspend fun getFaq(): FaqResponse? {
        return try {
            apiService.getFaq()
        } catch (e: Exception) {
            null
        }
    }
}
