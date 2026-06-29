package com.lolaspeak.lolaspeak.modules.winbackoffer.presenter

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
import java.lang.ref.WeakReference
import java.util.List
class WinbackOfferPresenter : WinbackOfferPresenterInput {
    private var xi: ,
    fun WinbackOfferPresenter(activity: WeakReference<WinbackOfferActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.close()
    }
    fun presentFeedbackScreen(): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayFeedbackScreen()
    }
    fun presentCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayCancellationReasons(reasons)
    }
    fun presentFeedbackNextButtonState(enabled: Boolean): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayFeedbackNextButtonState(enabled)
    }
    fun presentSubscriptionScreen(): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displaySubscriptionScreen()
    }
    fun presentOnlyOffer(): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayOnlyOffer()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayLoaderState(visible)
    }
    fun presentPrivacyPolicy(): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayPrivacyPolicy()
    }
    fun presentTermsAndConditions(): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayTermsAndConditions()
    }
    fun presentDiscountImage(discount: Int): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayDiscountImage(discount)
    }
    fun presentDiscountImageAnimation(): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayDiscountImageAnimation()
    }
    fun presentFullPrice(price: String): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayFullPrice(price)
    }
    fun presentPricePerWeek(pricePerWeek: String): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayPricePerWeek(pricePerWeek)
    }
    fun presentOfferTimer(expiresMillis: Long): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayOfferTimer(expiresMillis)
    }
    fun presentGratitudeBanner(): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displayGratitudeBanner()
    }
    fun presentSuccessScreen(successVideoUrl: String): Unit {
        val winbackOfferActivityInput: WinbackOfferActivityInput = activity.get()
        if (winbackOfferActivityInput != null) {
        winbackOfferActivityInput.displaySuccessScreen(successVideoUrl)
    }
}
