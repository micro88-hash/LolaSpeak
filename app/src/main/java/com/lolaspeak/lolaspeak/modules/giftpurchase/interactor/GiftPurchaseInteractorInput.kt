package com.lolaspeak.lolaspeak.modules.giftpurchase.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration

interface GiftPurchaseInteractorInput {

    fun initialize(): Unit
    fun requestToClose(): Unit
    fun close(): Unit
    fun requestOfferByDuration(offerDuration: OfferDuration): Unit
    fun requestPayment(activity: Activity): Unit
    fun requestActivationCodeCopy(): Unit
    fun requestActivationCodeShare(): Unit
}
