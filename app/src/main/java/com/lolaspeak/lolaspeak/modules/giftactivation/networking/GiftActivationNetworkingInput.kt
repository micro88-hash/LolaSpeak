package com.lolaspeak.lolaspeak.modules.giftactivation.networking

import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse

interface GiftActivationNetworkingInput {
    suspend fun activateGiftCode(code: String): GiftCodeActivationResponse?
}
