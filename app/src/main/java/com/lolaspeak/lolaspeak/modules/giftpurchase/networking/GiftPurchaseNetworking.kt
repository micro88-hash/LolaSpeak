package com.lolaspeak.lolaspeak.modules.giftpurchase.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse

class GiftPurchaseNetworking(
    private val apiService: NetworkApiService
) : GiftPurchaseNetworkingInput {

    override suspend fun generateGiftCode(
        purchaseId: String,
        params: GiftCodeGenerationParams
    ): GiftCodeGenerationResponse? {
        return (try {
            apiService.generateGiftCode(purchaseId, params)
        } catch (e: Exception) {
            null
        })
    }
}
