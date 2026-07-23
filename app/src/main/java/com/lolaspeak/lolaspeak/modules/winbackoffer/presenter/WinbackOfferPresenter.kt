package com.lolaspeak.lolaspeak.modules.winbackoffer.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
import java.lang.ref.WeakReference

class WinbackOfferPresenter(
    private val activity: WeakReference<WinbackOfferActivityInput>
) : WinbackOfferPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentFeedbackScreen() {
        activity.get()?.displayFeedbackScreen()
    }

    override fun presentCancellationReasons(reasons: List<UserComplaintReasonItem>) {
        activity.get()?.displayCancellationReasons(reasons)
    }

    override fun presentFeedbackNextButtonState(enabled: Boolean) {
        activity.get()?.displayFeedbackNextButtonState(enabled)
    }

    override fun presentSubscriptionScreen() {
        activity.get()?.displaySubscriptionScreen()
    }

    override fun presentOnlyOffer() {
        activity.get()?.displayOnlyOffer()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentPrivacyPolicy() {
        activity.get()?.displayPrivacyPolicy()
    }

    override fun presentTermsAndConditions() {
        activity.get()?.displayTermsAndConditions()
    }

    override fun presentDiscountImage(discount: Int) {
        activity.get()?.displayDiscountImage(discount)
    }

    override fun presentDiscountImageAnimation() {
        activity.get()?.displayDiscountImageAnimation()
    }

    override fun presentFullPrice(price: String) {
        activity.get()?.displayFullPrice(price)
    }

    override fun presentPricePerWeek(pricePerWeek: String) {
        activity.get()?.displayPricePerWeek(pricePerWeek)
    }

    override fun presentOfferTimer(expiresMillis: Long) {
        activity.get()?.displayOfferTimer(expiresMillis)
    }

    override fun presentGratitudeBanner() {
        activity.get()?.displayGratitudeBanner()
    }

    override fun presentSuccessScreen(successVideoUrl: String) {
        activity.get()?.displaySuccessScreen(successVideoUrl)
    }
}
