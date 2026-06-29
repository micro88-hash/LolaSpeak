package com.lolaspeak.lolaspeak.networking.model.familyplan

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class FamilyPlanDataResponse(
    val accounts: List<FamilyPlanAccount>,
    val available: Boolean,
    val totalAmount: Int,
    val usedAmount: Int
)
