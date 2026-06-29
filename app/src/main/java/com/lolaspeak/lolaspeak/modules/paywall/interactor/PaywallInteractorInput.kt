package com.lolaspeak.lolaspeak.modules.paywall.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
interface PaywallInteractorInput {

    fun closeButtonClick(): Unit
    fun initialize(): Unit
    fun onScroll(): Unit
    fun requestClose(): Unit
    fun requestOfferByDuration(offerDuration: OfferDuration): Unit
    fun requestPayment(activity: Activity): Unit
    fun requestPaywallOptionsModal(): Unit
    fun requestPriceAndDurationTextUpdate(offerDuration: OfferDuration): Unit
    fun requestPrivacyPolicy(): Unit
    fun requestTermsAndConditions(): Unit
    fun resetOfferDuration(): Unit
}
