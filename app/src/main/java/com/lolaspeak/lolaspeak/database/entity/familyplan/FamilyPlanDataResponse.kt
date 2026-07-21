package com.lolaspeak.lolaspeak.database.entity.familyplan


data class FamilyPlanDataResponse(
    val accounts: List<FamilyPlanAccount>,
    val available: Boolean,
    val totalAmount: Int,
    val usedAmount: Int
)
