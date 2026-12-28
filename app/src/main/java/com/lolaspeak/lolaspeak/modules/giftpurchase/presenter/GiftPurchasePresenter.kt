package com.lolaspeak.lolaspeak.modules.giftpurchase.presenter

import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.lang.ref.WeakReference

class GiftPurchasePresenter(
    private val activity: WeakReference<GiftPurchaseActivityInput>
) : GiftPurchasePresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentRepeatTap() {
        activity.get()?.displayRepeatTap()
    }

    override fun presentPriceData(annualPrice: String, threeMonthPrice: String) {
        activity.get()?.displayPriceData(annualPrice, threeMonthPrice)
    }

    override fun presentOptionsAnimation(currentOfferDuration: OfferDuration) {
        activity.get()?.displayOptionsAnimation(currentOfferDuration)
    }

    override fun presentCloseAlert() {
        activity.get()?.displayCloseAlert()
    }

    override fun presentPurchaseCompleted(purchasedDuration: Int, generatedGiftCode: String) {
        activity.get()?.displayPurchaseCompleted(purchasedDuration, generatedGiftCode)
    }

    override fun presentActivationCodeCopy(generatedGiftCode: String) {
        activity.get()?.displayActivationCodeCopy(generatedGiftCode)
    }

    override fun presentActivationCodeShare(purchasedDuration: Int, generatedGiftCode: String) {
        activity.get()?.displayActivationCodeShare(purchasedDuration, generatedGiftCode)
    }

    override fun presentContinueButtonState(loading: Boolean) {
        activity.get()?.displayContinueButtonState(loading)
    }
}
