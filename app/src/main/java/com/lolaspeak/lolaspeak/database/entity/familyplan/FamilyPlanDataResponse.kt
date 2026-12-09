package com.lolaspeak.lolaspeak.database.entity.familyplan


data class FamilyPlanDataResponse(
    val available: Boolean,
    val usedAmount: Int,
    val totalAmount: Int,
    val accounts: List<FamilyPlanAccount>
)
