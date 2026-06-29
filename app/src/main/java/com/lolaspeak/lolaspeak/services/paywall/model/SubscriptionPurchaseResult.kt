package com.lolaspeak.lolaspeak.services.paywall.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class SubscriptionPurchaseResult(
    val success: Boolean,
    val userCancelled: Boolean
)
