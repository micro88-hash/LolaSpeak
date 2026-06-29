package com.lolaspeak.lolaspeak.networking.model.purchases

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class PersonalOffersData(
    @SerializedName("expiration_at")
    val expirationAt: Long,
    @SerializedName("is_subscribed")
    val isSubscribed: Boolean,
    val state: String,
    @SerializedName("subscription_source")
    val subscriptionSource: String
)
