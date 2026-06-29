package com.lolaspeak.lolaspeak.modules.paywall.presenter

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
interface PaywallPresenterInput {

    fun closeActivity(): Unit
    fun hidePaywallOptions(): Unit
    fun presentBestOfferData(longOfferPrice: String, longOfferBasePrice: String): Unit
    fun presentBestOfferScreen(): Unit
    fun presentConfirmationAlert(): Unit
    fun presentContinueButton(): Unit
    fun presentDiscountAnimation(discount: Int): Unit
    fun presentFirstPaywallClosedBroadcast(): Unit
    fun presentFreeTrialContinueButton(trialPeriod: Int, longText: Boolean): Unit
    fun presentFullPriceOfferData(shortOfferDuration: OfferDuration, shortOfferPrice: String, shortOfferPricePerMonthOrWeek: String, shortOfferTrialPeriod: Int, longOfferDuration: OfferDuration, longOfferPrice: String, longOfferPricePerMonthOrWeek: String, longOfferTrialPeriod: Int, longSubscribeButtonText: Boolean): Unit
    fun presentFullPriceOfferScreen(isFreeTrialAvailable: Boolean, isDualOptionPaywall: Boolean): Unit
    fun presentLanguagesActivity(): Unit
    fun presentNormalCloseButtons(): Unit
    fun presentOfferTimer(expiresMillis: Long): Unit
    fun presentPaywallOptionsModal(): Unit
    fun presentPriceAndDurationText(trialPeriod: Int, price: String, offerDuration: OfferDuration): Unit
    fun presentPrivacyPolicy(): Unit
    fun presentRepeatTap(): Unit
    fun presentSpecialOfferData(shortOfferDuration: OfferDuration, shortOfferPrice: String, longOfferDuration: OfferDuration, longOfferPrice: String, longOfferBasePrice: String, longOfferPricePerMonth: String): Unit
    fun presentSpecialOfferScreen(): Unit
    fun presentSubscribeButton(): Unit
    fun presentSuccessScreen(successVideoUrl: String): Unit
    fun presentTermsAndConditions(): Unit
    fun setActivityResult(result: Int): Unit
}
