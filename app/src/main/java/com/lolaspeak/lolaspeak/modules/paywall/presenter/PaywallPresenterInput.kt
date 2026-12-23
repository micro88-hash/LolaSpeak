package com.lolaspeak.lolaspeak.modules.paywall.presenter

import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration

interface PaywallPresenterInput {
    fun presentFullPriceOfferScreen(isFreeTrialAvailable: Boolean, isDualOptionPaywall: Boolean)
    fun presentSpecialOfferScreen()
    fun presentBestOfferScreen()
    fun presentOfferTimer(expiresMillis: Long)
    fun presentFullPriceOfferData(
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
    fun presentFreeTrialContinueButton(trialPeriod: Int, longText: Boolean)
    fun presentSubscribeButton()
    fun presentContinueButton()
    fun presentNormalCloseButtons()
    fun presentSpecialOfferData(
        shortOfferDuration: OfferDuration,
        shortOfferPrice: String,
        longOfferDuration: OfferDuration,
        longOfferPrice: String,
        longOfferBasePrice: String,
        longOfferPricePerMonth: String
    )
    fun presentBestOfferData(longOfferPrice: String, longOfferBasePrice: String)
    fun presentDiscountAnimation(discount: Int)
    fun presentRepeatTap()
    fun presentPaywallOptionsModal()
    fun hidePaywallOptions()
    fun presentTermsAndConditions()
    fun presentPrivacyPolicy()
    fun presentConfirmationAlert()
    fun presentSuccessScreen(successVideoUrl: String)
    fun setActivityResult(result: Int)
    fun closeActivity()
    fun presentPriceAndDurationText(trialPeriod: Int, price: String, offerDuration: OfferDuration)
    fun presentFirstPaywallClosedBroadcast()
    fun presentFirstLaunchLanguage()
}
