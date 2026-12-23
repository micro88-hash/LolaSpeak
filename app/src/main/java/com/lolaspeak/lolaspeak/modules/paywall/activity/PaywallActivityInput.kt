package com.lolaspeak.lolaspeak.modules.paywall.activity

import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration

interface PaywallActivityInput {
    fun displayFullPriceOfferScreen(isFreeTrialAvailable: Boolean, isDualOptionPaywall: Boolean)
    fun displaySpecialOfferScreen()
    fun displayBestOfferScreen()
    fun displayOfferTimer(expiresMillis: Long)
    fun displayFullPriceOfferData(
        shortOfferDuration: OfferDuration,
        shortOfferPrice: String,
        shortOfferPricePerMonthOrWeek: String,
        shortOfferTrialPeriod: Int,
        longOfferDuration: OfferDuration,
        longOfferPrice: String,
        longOfferPricePerMonthOrWeek: String,
        longOfferTrialPeriod: Int,
        longSubscribeButtonText: Boolean
    )
    fun displayFreeTrialContinueButton(trialPeriod: Int, longText: Boolean)
    fun displaySubscribeButton()
    fun displayContinueButton()
    fun displayNormalCloseButtons()
    fun displaySpecialOfferData(
        shortOfferDuration: OfferDuration,
        shortOfferPrice: String,
        longOfferDuration: OfferDuration,
        longOfferPrice: String,
        longOfferBasePrice: String,
        longOfferPricePerMonth: String
    )
    fun displayBestOfferData(longOfferPrice: String, longOfferBasePrice: String)
    fun displayDiscountAnimation(discount: Int)
    fun displayRepeatTap()
    fun displayPaywallOptionsModal()
    fun hidePaywallOptions()
    fun displayTermsAndConditions()
    fun displayPrivacyPolicy()
    fun displayConfirmationAlert()
    fun displaySuccessScreen(successVideoUrl: String)
    fun setActivityResult(result: Int)
    fun closeActivity()
    fun displayPriceAndDurationText(trialPeriod: Int, price: String, offerDuration: OfferDuration)
    fun displayFirstPaywallClosedBroadcast()
    fun displayFirstLaunchLanguage()
}
