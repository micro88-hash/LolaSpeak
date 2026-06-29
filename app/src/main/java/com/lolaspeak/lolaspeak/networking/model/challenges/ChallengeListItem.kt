package com.lolaspeak.lolaspeak.networking.model.challenges

import com.facebook.appevents.iap.InAppPurchaseConstants
data class ChallengeListItem(
    val available: Boolean,
    val cover: String,
    val description: String,
    val id: Int,
    val name: String,
    val position: Int,
    val started: Boolean
)
