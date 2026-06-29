package com.lolaspeak.lolaspeak.modules.giftpurchaselist.presenter

import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivityInput
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
import java.lang.ref.WeakReference
import java.util.List
class GiftPurchaseListPresenter : GiftPurchaseListPresenterInput {
    private var xi: ,
    fun GiftPurchaseListPresenter(activity: WeakReference<GiftPurchaseListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val giftPurchaseListActivityInput: GiftPurchaseListActivityInput = activity.get()
        if (giftPurchaseListActivityInput != null) {
        giftPurchaseListActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val giftPurchaseListActivityInput: GiftPurchaseListActivityInput = activity.get()
        if (giftPurchaseListActivityInput != null) {
        giftPurchaseListActivityInput.displayLoaderState(visible)
    }
    fun presentGiftPurchaseList(purchases: List<GiftPurchase>): Unit {
        val giftPurchaseListActivityInput: GiftPurchaseListActivityInput = activity.get()
        if (giftPurchaseListActivityInput != null) {
        giftPurchaseListActivityInput.displayGiftPurchaseList(purchases)
    }
    fun presentActivationCodeShare(totalMonths: Int, code: String): Unit {
        val giftPurchaseListActivityInput: GiftPurchaseListActivityInput = activity.get()
        if (giftPurchaseListActivityInput != null) {
        giftPurchaseListActivityInput.displayActivationCodeShare(totalMonths, code)
    }
}
