package com.lolaspeak.lolaspeak.modules.faqlist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse

class FaqListNetworking(
    private val apiService: NetworkApiService
) : FaqListNetworkingInput {

    override suspend fun getFaq(): FaqResponse? {
        return try {
            apiService.getFaq()
        } catch (e: Exception) {
            null
        }
    }
}
