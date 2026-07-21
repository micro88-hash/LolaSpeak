package com.lolaspeak.lolaspeak.database.entity.purchases

import androidx.room.ColumnInfo

data class SubscriptionInfoData(
    @ColumnInfo("is_subscribed")
    val isSubscribed: Boolean,
    @ColumnInfo("subscription_source")
    val subscriptionSource: String?
)
