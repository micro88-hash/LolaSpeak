package com.lolaspeak.lolaspeak.modules.giftpurchase.activity

import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration

interface GiftPurchaseActivityInput {

    fun close(): Unit
    fun displayRepeatTap(): Unit
    fun displayPriceData(annualPrice: String, threeMonthPrice: String): Unit
    fun displayOptionsAnimation(currentOfferDuration: OfferDuration): Unit
    fun displayCloseAlert(): Unit
    fun displayPurchaseCompleted(purchasedDuration: Int, generatedGiftCode: String): Unit
    fun displayActivationCodeCopy(generatedGiftCode: String): Unit
    fun displayActivationCodeShare(purchasedDuration: Int, generatedGiftCode: String): Unit
    fun displayContinueButtonState(loading: Boolean): Unit
}
