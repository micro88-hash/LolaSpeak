package com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchaseListResponse

class GiftPurchaseListNetworking(
    private val apiService: BackendService
) : GiftPurchaseListNetworkingInput {

    override suspend fun getGiftPurchaseList(): GiftPurchaseListResponse? {
        return (try {
            apiService.getGiftPurchaseList()
        } catch (e: Exception) {
            null
        })
    }
}
