package com.lolaspeak.lolaspeak.database.entity.familyplan


data class FamilyPlanAccount(
    val id: Int,
    val email: String,
    val state: FamilyPlanAccountState
)
