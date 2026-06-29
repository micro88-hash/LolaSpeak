package com.lolaspeak.lolaspeak.services.paywall.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class ConsumablePurchaseResult(
    val orderId: String,
    val success: Boolean,
    val userCancelled: Boolean
)
