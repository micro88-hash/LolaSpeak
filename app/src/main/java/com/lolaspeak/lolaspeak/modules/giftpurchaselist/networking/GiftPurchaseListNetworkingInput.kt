package com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking

import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchaseListResponse
import kotlin.coroutines.Continuation
interface GiftPurchaseListNetworkingInput {

    suspend fun getGiftPurchaseList(): Any
}
