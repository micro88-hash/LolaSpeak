package com.lolaspeak.lolaspeak.modules.giftpurchase.presenter

import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.lang.ref.WeakReference
class GiftPurchasePresenter : GiftPurchasePresenterInput {
    private var xi: ,
    fun GiftPurchasePresenter(activity: WeakReference<GiftPurchaseActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val giftPurchaseActivityInput: GiftPurchaseActivityInput = activity.get()
        if (giftPurchaseActivityInput != null) {
        giftPurchaseActivityInput.close()
    }
    fun presentRepeatTap(): Unit {
        val giftPurchaseActivityInput: GiftPurchaseActivityInput = activity.get()
        if (giftPurchaseActivityInput != null) {
        giftPurchaseActivityInput.displayRepeatTap()
    }
    fun presentPriceData(annualPrice: String, threeMonthPrice: String): Unit {
        val giftPurchaseActivityInput: GiftPurchaseActivityInput = activity.get()
        if (giftPurchaseActivityInput != null) {
        giftPurchaseActivityInput.displayPriceData(annualPrice, threeMonthPrice)
    }
    fun presentOptionsAnimation(currentOfferDuration: OfferDuration): Unit {
        val giftPurchaseActivityInput: GiftPurchaseActivityInput = activity.get()
        if (giftPurchaseActivityInput != null) {
        giftPurchaseActivityInput.displayOptionsAnimation(currentOfferDuration)
    }
    fun presentCloseAlert(): Unit {
        val giftPurchaseActivityInput: GiftPurchaseActivityInput = activity.get()
        if (giftPurchaseActivityInput != null) {
        giftPurchaseActivityInput.displayCloseAlert()
    }
    fun presentPurchaseCompleted(purchasedDuration: Int, generatedGiftCode: String): Unit {
        val giftPurchaseActivityInput: GiftPurchaseActivityInput = activity.get()
        if (giftPurchaseActivityInput != null) {
        giftPurchaseActivityInput.displayPurchaseCompleted(purchasedDuration, generatedGiftCode)
    }
    fun presentActivationCodeCopy(generatedGiftCode: String): Unit {
        val giftPurchaseActivityInput: GiftPurchaseActivityInput = activity.get()
        if (giftPurchaseActivityInput != null) {
        giftPurchaseActivityInput.displayActivationCodeCopy(generatedGiftCode)
    }
    fun presentActivationCodeShare(purchasedDuration: Int, generatedGiftCode: String): Unit {
        val giftPurchaseActivityInput: GiftPurchaseActivityInput = activity.get()
        if (giftPurchaseActivityInput != null) {
        giftPurchaseActivityInput.displayActivationCodeShare(purchasedDuration, generatedGiftCode)
    }
    fun presentContinueButtonState(loading: Boolean): Unit {
        val giftPurchaseActivityInput: GiftPurchaseActivityInput = activity.get()
        if (giftPurchaseActivityInput != null) {
        giftPurchaseActivityInput.displayContinueButtonState(loading)
    }
}
