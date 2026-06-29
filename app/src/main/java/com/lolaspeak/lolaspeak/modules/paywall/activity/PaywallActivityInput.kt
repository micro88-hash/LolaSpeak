package com.lolaspeak.lolaspeak.modules.paywall.activity

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
interface PaywallActivityInput {

    fun closeActivity(): Unit
    fun displayBestOfferData(longOfferPrice: String, longOfferBasePrice: String): Unit
    fun displayBestOfferScreen(): Unit
    fun displayConfirmationAlert(): Unit
    fun displayContinueButton(): Unit
    fun displayDiscountAnimation(discount: Int): Unit
    fun displayFirstPaywallClosedBroadcast(): Unit
    fun displayFreeTrialContinueButton(trialPeriod: Int, longText: Boolean): Unit
    fun displayFullPriceOfferData(shortOfferDuration: OfferDuration, shortOfferPrice: String, shortOfferPricePerMonthOrWeek: String, shortOfferTrialPeriod: Int, longOfferDuration: OfferDuration, longOfferPrice: String, longOfferPricePerMonthOrWeek: String, longOfferTrialPeriod: Int, longSubscribeButtonText: Boolean): Unit
    fun displayFullPriceOfferScreen(isFreeTrialAvailable: Boolean, isDualOptionPaywall: Boolean): Unit
    fun displayLanguagesActivity(): Unit
    fun displayNormalCloseButtons(): Unit
    fun displayOfferTimer(expiresMillis: Long): Unit
    fun displayPaywallOptionsModal(): Unit
    fun displayPriceAndDurationText(trialPeriod: Int, price: String, offerDuration: OfferDuration): Unit
    fun displayPrivacyPolicy(): Unit
    fun displayRepeatTap(): Unit
    fun displaySpecialOfferData(shortOfferDuration: OfferDuration, shortOfferPrice: String, longOfferDuration: OfferDuration, longOfferPrice: String, longOfferBasePrice: String, longOfferPricePerMonth: String): Unit
    fun displaySpecialOfferScreen(): Unit
    fun displaySubscribeButton(): Unit
    fun displaySuccessScreen(successVideoUrl: String): Unit
    fun displayTermsAndConditions(): Unit
    fun hidePaywallOptions(): Unit
    fun setActivityResult(result: Int): Unit
}
