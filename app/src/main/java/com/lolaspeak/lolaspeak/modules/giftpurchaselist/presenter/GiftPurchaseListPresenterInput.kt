package com.lolaspeak.lolaspeak.modules.giftpurchaselist.presenter

import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase

interface GiftPurchaseListPresenterInput {

    fun close(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentGiftPurchaseList(purchases: List<GiftPurchase>): Unit
    fun presentActivationCodeShare(totalMonths: Int, code: String): Unit
}
