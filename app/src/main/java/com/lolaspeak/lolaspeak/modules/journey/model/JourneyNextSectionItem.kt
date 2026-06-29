package com.lolaspeak.lolaspeak.modules.journey.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class JourneyNextSectionItem(
    val available: Boolean,
    val description: String,
    val id: Int,
    val image: String,
    val name: String,
    val position: Int,
    val showViewAllButton: Boolean,
    val totalLessons: Int
)
