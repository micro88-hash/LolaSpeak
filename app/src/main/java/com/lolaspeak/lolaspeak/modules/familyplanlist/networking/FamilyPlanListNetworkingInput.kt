package com.lolaspeak.lolaspeak.modules.familyplanlist.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse

interface FamilyPlanListNetworkingInput {
    suspend fun getFamilyplanData(): FamilyPlanDataResponse?
    suspend fun deleteFamilyPlanAccount(id: Int): OkResponse?
}
