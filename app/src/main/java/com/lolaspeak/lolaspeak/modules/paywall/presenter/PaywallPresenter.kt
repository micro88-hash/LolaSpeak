package com.lolaspeak.lolaspeak.modules.paywall.presenter

import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.lang.ref.WeakReference

class PaywallPresenter(
    private val activity: WeakReference<PaywallActivityInput>
) : PaywallPresenterInput {

    override fun presentFullPriceOfferScreen(isFreeTrialAvailable: Boolean, isDualOptionPaywall: Boolean) {
        activity.get()?.displayFullPriceOfferScreen(isFreeTrialAvailable, isDualOptionPaywall)
    }

    override fun presentSpecialOfferScreen() {
        activity.get()?.displaySpecialOfferScreen()
    }

    override fun presentBestOfferScreen() {
        activity.get()?.displayBestOfferScreen()
    }

    override fun presentOfferTimer(expiresMillis: Long) {
        activity.get()?.displayOfferTimer(expiresMillis)
    }

    override fun presentFullPriceOfferData(
        shortOfferDuration: OfferDuration,
        shortOfferPrice: String,
        shortOfferPricePerMonthOrWeek: String,
        shortOfferTrialPeriod: Int,
        longOfferDuration: OfferDuration,
        longOfferPrice: String,
        longOfferPricePerMonthOrWeek: String,
        longOfferTrialPeriod: Int,
        longSubscribeButtonText: Boolean
    ) {
        activity.get()?.displayFullPriceOfferData(
            shortOfferDuration,
            shortOfferPrice,
            shortOfferPricePerMonthOrWeek,
            shortOfferTrialPeriod,
            longOfferDuration,
            longOfferPrice,
            longOfferPricePerMonthOrWeek,
            longOfferTrialPeriod,
            longSubscribeButtonText
        )
    }

    override fun presentFreeTrialContinueButton(trialPeriod: Int, longText: Boolean) {
        activity.get()?.displayFreeTrialContinueButton(trialPeriod, longText)
    }

    override fun presentSubscribeButton() {
        activity.get()?.displaySubscribeButton()
    }

    override fun presentContinueButton() {
        activity.get()?.displayContinueButton()
    }

    override fun presentNormalCloseButtons() {
        activity.get()?.displayNormalCloseButtons()
    }

    override fun presentSpecialOfferData(
        shortOfferDuration: OfferDuration,
        shortOfferPrice: String,
        longOfferDuration: OfferDuration,
        longOfferPrice: String,
        longOfferBasePrice: String,
        longOfferPricePerMonth: String
    ) {
        activity.get()?.displaySpecialOfferData(
            shortOfferDuration,
            shortOfferPrice,
            longOfferDuration,
            longOfferPrice,
            longOfferBasePrice,
            longOfferPricePerMonth
        )
    }

    override fun presentBestOfferData(longOfferPrice: String, longOfferBasePrice: String) {
        activity.get()?.displayBestOfferData(longOfferPrice, longOfferBasePrice)
    }

    override fun presentDiscountAnimation(discount: Int) {
        activity.get()?.displayDiscountAnimation(discount)
    }

    override fun presentRepeatTap() {
        activity.get()?.displayRepeatTap()
    }

    override fun presentPaywallOptionsModal() {
        activity.get()?.displayPaywallOptionsModal()
    }

    override fun hidePaywallOptions() {
        activity.get()?.hidePaywallOptions()
    }

    override fun presentTermsAndConditions() {
        activity.get()?.displayTermsAndConditions()
    }

    override fun presentPrivacyPolicy() {
        activity.get()?.displayPrivacyPolicy()
    }

    override fun presentConfirmationAlert() {
        activity.get()?.displayConfirmationAlert()
    }

    override fun presentSuccessScreen(successVideoUrl: String) {
        activity.get()?.displaySuccessScreen(successVideoUrl)
    }

    override fun setActivityResult(result: Int) {
        activity.get()?.setActivityResult(result)
    }

    override fun closeActivity() {
        activity.get()?.closeActivity()
    }

    override fun presentPriceAndDurationText(trialPeriod: Int, price: String, offerDuration: OfferDuration) {
        activity.get()?.displayPriceAndDurationText(trialPeriod, price, offerDuration)
    }

    override fun presentFirstPaywallClosedBroadcast() {
        activity.get()?.displayFirstPaywallClosedBroadcast()
    }

    override fun presentFirstLaunchLanguage() {
        activity.get()?.displayFirstLaunchLanguage()
    }
}
