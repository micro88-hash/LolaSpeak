package com.lolaspeak.lolaspeak.networking.model.journey

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class JourneySection(
    val id: Int,
    val image: String,
    val name: String,
    val position: Int,
    val units: List<JourneyUnit>
)
