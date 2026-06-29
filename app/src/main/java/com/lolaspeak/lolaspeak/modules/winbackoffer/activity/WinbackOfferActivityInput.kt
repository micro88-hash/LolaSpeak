package com.lolaspeak.lolaspeak.modules.winbackoffer.activity

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import java.util.List
interface WinbackOfferActivityInput {

    fun close(): Unit
    fun displayCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit
    fun displayDiscountImage(discount: Int): Unit
    fun displayDiscountImageAnimation(): Unit
    fun displayFeedbackNextButtonState(enabled: Boolean): Unit
    fun displayFeedbackScreen(): Unit
    fun displayFullPrice(price: String): Unit
    fun displayGratitudeBanner(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayOfferTimer(expiresMillis: Long): Unit
    fun displayOnlyOffer(): Unit
    fun displayPricePerWeek(pricePerWeek: String): Unit
    fun displayPrivacyPolicy(): Unit
    fun displaySubscriptionScreen(): Unit
    fun displaySuccessScreen(successVideoUrl: String): Unit
    fun displayTermsAndConditions(): Unit
}
