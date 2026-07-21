package com.lolaspeak.lolaspeak.database.entity.purchases

import androidx.room.ColumnInfo

data class PersonalOffersData(
    @ColumnInfo("is_subscribed")
    val isSubscribed: Boolean,
    val state: String?,
    @ColumnInfo("expiration_at")
    val expirationAt: Long?,
    @ColumnInfo("subscription_source")
    val subscriptionSource: String?
)
