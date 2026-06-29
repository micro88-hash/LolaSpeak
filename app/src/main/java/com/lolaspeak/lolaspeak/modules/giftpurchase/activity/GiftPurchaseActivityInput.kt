package com.lolaspeak.lolaspeak.modules.giftpurchase.activity

import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
interface GiftPurchaseActivityInput {

    fun close(): Unit
    fun displayActivationCodeCopy(generatedGiftCode: String): Unit
    fun displayActivationCodeShare(purchasedDuration: Int, generatedGiftCode: String): Unit
    fun displayCloseAlert(): Unit
    fun displayContinueButtonState(loading: Boolean): Unit
    fun displayOptionsAnimation(currentOfferDuration: OfferDuration): Unit
    fun displayPriceData(annualPrice: String, threeMonthPrice: String): Unit
    fun displayPurchaseCompleted(purchasedDuration: Int, generatedGiftCode: String): Unit
    fun displayRepeatTap(): Unit
}
