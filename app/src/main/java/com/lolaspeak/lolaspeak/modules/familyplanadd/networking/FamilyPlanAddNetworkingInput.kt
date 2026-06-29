package com.lolaspeak.lolaspeak.modules.familyplanadd.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountRequest
import kotlin.coroutines.Continuation
interface FamilyPlanAddNetworkingInput {

    suspend fun addFamilyPlanAccount(familyPlanAccountRequest: FamilyPlanAccountRequest): Any
}
