package com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor

import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase

interface GiftPurchaseListInteractorInput {

    fun initialize(): Unit
    fun close(): Unit
    fun requestActivationCodeShare(item: GiftPurchase): Unit
}
