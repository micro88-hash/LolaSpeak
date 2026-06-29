package com.lolaspeak.lolaspeak.networking.model.familyplan

import com.facebook.appevents.iap.InAppPurchaseConstants
data class FamilyPlanAccount(
    val email: String,
    val id: Int,
    val state: FamilyPlanAccountState
)
