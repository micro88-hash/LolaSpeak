package com.lolaspeak.lolaspeak.modules.winbackoffer.activity

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface WinbackOfferActivityInput {
    fun close()
    fun displayFeedbackScreen()
    fun displayCancellationReasons(reasons: List<UserComplaintReasonItem>)
    fun displayFeedbackNextButtonState(enabled: Boolean)
    fun displaySubscriptionScreen()
    fun displayOnlyOffer()
    fun displayLoaderState(visible: Boolean)
    fun displayPrivacyPolicy()
    fun displayTermsAndConditions()
    fun displayDiscountImage(discount: Int)
    fun displayDiscountImageAnimation()
    fun displayFullPrice(price: String)
    fun displayPricePerWeek(pricePerWeek: String)
    fun displayOfferTimer(expiresMillis: Long)
    fun displayGratitudeBanner()
    fun displaySuccessScreen(successVideoUrl: String)
}
