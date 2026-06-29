package com.lolaspeak.lolaspeak.modules.giftpurchase.presenter

import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
interface GiftPurchasePresenterInput {

    fun close(): Unit
    fun presentActivationCodeCopy(generatedGiftCode: String): Unit
    fun presentActivationCodeShare(purchasedDuration: Int, generatedGiftCode: String): Unit
    fun presentCloseAlert(): Unit
    fun presentContinueButtonState(loading: Boolean): Unit
    fun presentOptionsAnimation(currentOfferDuration: OfferDuration): Unit
    fun presentPriceData(annualPrice: String, threeMonthPrice: String): Unit
    fun presentPurchaseCompleted(purchasedDuration: Int, generatedGiftCode: String): Unit
    fun presentRepeatTap(): Unit
}
