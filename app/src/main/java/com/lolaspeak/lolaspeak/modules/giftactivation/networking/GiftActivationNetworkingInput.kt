package com.lolaspeak.lolaspeak.modules.giftactivation.networking

import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse
import kotlin.coroutines.Continuation
interface GiftActivationNetworkingInput {

    suspend fun activateGiftCode(str: String): Any
}
