package com.lolaspeak.lolaspeak.modules.paywall.presenter

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.lang.ref.WeakReference
class PaywallPresenter : PaywallPresenterInput {
    private var k: ,
    fun PaywallPresenter(activity: WeakReference<PaywallActivityInput>): public {
        activity = activity
    }
    fun presentFullPriceOfferScreen(isFreeTrialAvailable: Boolean, isDualOptionPaywall: Boolean): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayFullPriceOfferScreen(isFreeTrialAvailable, isDualOptionPaywall)
    }
    fun presentSpecialOfferScreen(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displaySpecialOfferScreen()
    }
    fun presentBestOfferScreen(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayBestOfferScreen()
    }
    fun presentOfferTimer(expiresMillis: Long): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayOfferTimer(expiresMillis)
    }
    fun presentFullPriceOfferData(shortOfferDuration: OfferDuration, shortOfferPrice: String, shortOfferPricePerMonthOrWeek: String, shortOfferTrialPeriod: Int, longOfferDuration: OfferDuration, longOfferPrice: String, longOfferPricePerMonthOrWeek: String, longOfferTrialPeriod: Int, longSubscribeButtonText: Boolean): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayFullPriceOfferData(shortOfferDuration, shortOfferPrice, shortOfferPricePerMonthOrWeek, shortOfferTrialPeriod, longOfferDuration, longOfferPrice, longOfferPricePerMonthOrWeek, longOfferTrialPeriod, longSubscribeButtonText)
    }
    fun presentFreeTrialContinueButton(trialPeriod: Int, longText: Boolean): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayFreeTrialContinueButton(trialPeriod, longText)
    }
    fun presentSubscribeButton(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displaySubscribeButton()
    }
    fun presentContinueButton(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayContinueButton()
    }
    fun presentNormalCloseButtons(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayNormalCloseButtons()
    }
    fun presentSpecialOfferData(shortOfferDuration: OfferDuration, shortOfferPrice: String, longOfferDuration: OfferDuration, longOfferPrice: String, longOfferBasePrice: String, longOfferPricePerMonth: String): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displaySpecialOfferData(shortOfferDuration, shortOfferPrice, longOfferDuration, longOfferPrice, longOfferBasePrice, longOfferPricePerMonth)
    }
    fun presentBestOfferData(longOfferPrice: String, longOfferBasePrice: String): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayBestOfferData(longOfferPrice, longOfferBasePrice)
    }
    fun presentDiscountAnimation(discount: Int): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayDiscountAnimation(discount)
    }
    fun presentRepeatTap(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayRepeatTap()
    }
    fun presentPaywallOptionsModal(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayPaywallOptionsModal()
    }
    fun hidePaywallOptions(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.hidePaywallOptions()
    }
    fun presentTermsAndConditions(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayTermsAndConditions()
    }
    fun presentPrivacyPolicy(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayPrivacyPolicy()
    }
    fun presentConfirmationAlert(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayConfirmationAlert()
    }
    fun presentSuccessScreen(successVideoUrl: String): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displaySuccessScreen(successVideoUrl)
    }
    fun setActivityResult(result: Int): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.setActivityResult(-1)
    }
    fun closeActivity(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.closeActivity()
    }
    fun presentPriceAndDurationText(trialPeriod: Int, price: String, offerDuration: OfferDuration): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayPriceAndDurationText(trialPeriod, price, offerDuration)
    }
    fun presentFirstPaywallClosedBroadcast(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayFirstPaywallClosedBroadcast()
    }
    fun presentLanguagesActivity(): Unit {
        val paywallActivityInput: PaywallActivityInput = activity.get()
        if (paywallActivityInput != null) {
        paywallActivityInput.displayLanguagesActivity()
    }
}
