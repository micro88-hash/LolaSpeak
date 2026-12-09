package com.lolaspeak.lolaspeak.services.paywall.model

data class SubscriptionData(
    val isSubscribed: Boolean,
    val subscriptionSource: SubscriptionSource
) {
    constructor() : this(false, SubscriptionSource.UNDEFINED)
}
