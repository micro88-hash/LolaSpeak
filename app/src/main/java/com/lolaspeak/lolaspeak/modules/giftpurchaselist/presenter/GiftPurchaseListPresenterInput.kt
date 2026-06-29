package com.lolaspeak.lolaspeak.modules.giftpurchaselist.presenter

import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
import java.util.List
interface GiftPurchaseListPresenterInput {

    fun close(): Unit
    fun presentActivationCodeShare(totalMonths: Int, code: String): Unit
    fun presentGiftPurchaseList(purchases: List<GiftPurchase>): Unit
    fun presentLoaderState(visible: Boolean): Unit
}
