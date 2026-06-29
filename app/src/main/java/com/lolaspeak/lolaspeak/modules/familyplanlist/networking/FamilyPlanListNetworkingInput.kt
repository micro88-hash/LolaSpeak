package com.lolaspeak.lolaspeak.modules.familyplanlist.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse
import kotlin.coroutines.Continuation
interface FamilyPlanListNetworkingInput {

    suspend fun deleteFamilyPlanAccount(i: Int): Any
    suspend fun getFamilyplanData(): Any
}
