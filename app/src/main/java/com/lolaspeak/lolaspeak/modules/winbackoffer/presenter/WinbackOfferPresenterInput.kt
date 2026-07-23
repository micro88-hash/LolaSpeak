package com.lolaspeak.lolaspeak.modules.winbackoffer.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface WinbackOfferPresenterInput {
    fun close()
    fun presentFeedbackScreen()
    fun presentCancellationReasons(reasons: List<UserComplaintReasonItem>)
    fun presentFeedbackNextButtonState(enabled: Boolean)
    fun presentSubscriptionScreen()
    fun presentOnlyOffer()
    fun presentLoaderState(visible: Boolean)
    fun presentPrivacyPolicy()
    fun presentTermsAndConditions()
    fun presentDiscountImage(discount: Int)
    fun presentDiscountImageAnimation()
    fun presentFullPrice(price: String)
    fun presentPricePerWeek(pricePerWeek: String)
    fun presentOfferTimer(expiresMillis: Long)
    fun presentGratitudeBanner()
    fun presentSuccessScreen(successVideoUrl: String)
}
