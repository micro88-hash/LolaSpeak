package com.lolaspeak.lolaspeak.services.paywall.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class SubscriptionData(
    val isSubscribed: Boolean,
    val subscriptionSource: SubscriptionSource
)
