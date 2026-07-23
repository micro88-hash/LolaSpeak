package com.lolaspeak.lolaspeak.modules.giftactivation.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse

class GiftActivationNetworking(
    private val apiService: NetworkApiService
) : GiftActivationNetworkingInput {

    override suspend fun activateGiftCode(code: String): GiftCodeActivationResponse? {
        return try {
            apiService.activateGiftCode(code)
        } catch (e: Exception) {
            null
        }
    }
}
