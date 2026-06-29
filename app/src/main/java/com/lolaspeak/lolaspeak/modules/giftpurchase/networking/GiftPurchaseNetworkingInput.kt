package com.lolaspeak.lolaspeak.modules.giftpurchase.networking

import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse
import kotlin.coroutines.Continuation
interface GiftPurchaseNetworkingInput {

    suspend fun generateGiftCode(str: String, giftCodeGenerationParams: GiftCodeGenerationParams): Any
}
