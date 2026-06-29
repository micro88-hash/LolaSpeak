package com.lolaspeak.lolaspeak.modules.winbackoffer.presenter

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import java.util.List
interface WinbackOfferPresenterInput {

    fun close(): Unit
    fun presentCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit
    fun presentDiscountImage(discount: Int): Unit
    fun presentDiscountImageAnimation(): Unit
    fun presentFeedbackNextButtonState(enabled: Boolean): Unit
    fun presentFeedbackScreen(): Unit
    fun presentFullPrice(price: String): Unit
    fun presentGratitudeBanner(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentOfferTimer(expiresMillis: Long): Unit
    fun presentOnlyOffer(): Unit
    fun presentPricePerWeek(pricePerWeek: String): Unit
    fun presentPrivacyPolicy(): Unit
    fun presentSubscriptionScreen(): Unit
    fun presentSuccessScreen(successVideoUrl: String): Unit
    fun presentTermsAndConditions(): Unit
}
