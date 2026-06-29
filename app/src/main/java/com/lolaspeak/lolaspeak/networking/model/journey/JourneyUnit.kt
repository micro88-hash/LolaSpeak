package com.lolaspeak.lolaspeak.networking.model.journey

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class JourneyUnit(
    val completed: Boolean,
    val id: Int,
    val items: List<JourneyUnitItem>,
    val name: String
)
