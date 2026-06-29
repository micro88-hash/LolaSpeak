package com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity

import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
import java.util.List
interface GiftPurchaseListActivityInput {

    fun close(): Unit
    fun displayActivationCodeShare(totalMonths: Int, code: String): Unit
    fun displayGiftPurchaseList(purchases: List<GiftPurchase>): Unit
    fun displayLoaderState(visible: Boolean): Unit
}
