package com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor

import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
interface GiftPurchaseListInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestActivationCodeShare(item: GiftPurchase): Unit
}
