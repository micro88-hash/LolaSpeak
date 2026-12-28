package com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity

import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase

interface GiftPurchaseListActivityInput {

    fun close(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayGiftPurchaseList(purchases: List<GiftPurchase>): Unit
    fun displayActivationCodeShare(totalMonths: Int, code: String): Unit
}
