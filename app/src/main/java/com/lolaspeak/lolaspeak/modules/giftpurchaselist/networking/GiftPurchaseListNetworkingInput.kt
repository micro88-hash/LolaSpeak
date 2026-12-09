package com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking

import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchaseListResponse

interface GiftPurchaseListNetworkingInput {

    suspend fun getGiftPurchaseList(): GiftPurchaseListResponse?
}
