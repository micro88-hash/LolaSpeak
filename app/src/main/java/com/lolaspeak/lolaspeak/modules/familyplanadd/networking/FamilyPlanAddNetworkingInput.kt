package com.lolaspeak.lolaspeak.modules.familyplanadd.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountRequest

interface FamilyPlanAddNetworkingInput {
    suspend fun addFamilyPlanAccount(request: FamilyPlanAccountRequest): OkResponse?
}
