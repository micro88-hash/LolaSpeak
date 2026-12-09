package com.lolaspeak.lolaspeak.database.entity.purchases


data class PersonalOffersData(
    val isSubscribed: Boolean,
    val state: String?,
    val expirationAt: Long?,
    val subscriptionSource: String?
)
