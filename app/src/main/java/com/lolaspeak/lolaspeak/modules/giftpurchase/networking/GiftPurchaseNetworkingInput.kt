package com.lolaspeak.lolaspeak.modules.giftpurchase.networking

import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse

interface GiftPurchaseNetworkingInput {

    suspend fun generateGiftCode(
        purchaseId: String,
        params: GiftCodeGenerationParams
    ): GiftCodeGenerationResponse?
}
