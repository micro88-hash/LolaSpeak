package com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchaseListResponse

class GiftPurchaseListNetworking(
    private val apiService: NetworkApiService
) : GiftPurchaseListNetworkingInput {

    override suspend fun getGiftPurchaseList(): GiftPurchaseListResponse? {
        return (try {
            apiService.getGiftPurchaseList()
        } catch (e: Exception) {
            null
        })
    }
}
