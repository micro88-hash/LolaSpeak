package com.lolaspeak.lolaspeak.networking.model.familyplan


data class FamilyPlanDataResponse(
    val available: Boolean,
    val usedAmount: Int,
    val totalAmount: Int,
    val accounts: List<FamilyPlanAccount>
)
