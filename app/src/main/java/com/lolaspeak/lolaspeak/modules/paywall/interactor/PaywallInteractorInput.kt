package com.lolaspeak.lolaspeak.modules.paywall.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration

interface PaywallInteractorInput {
    fun initialize()
    fun requestPayment(activity: Activity)
    fun requestPaywallOptionsModal()
    fun requestOfferByDuration(offerDuration: OfferDuration)
    fun resetOfferDuration()
    fun requestPrivacyPolicy()
    fun requestTermsAndConditions()
    fun closeButtonClick()
    fun requestClose()
    fun onScroll()
    fun requestPriceAndDurationTextUpdate(offerDuration: OfferDuration)
}
