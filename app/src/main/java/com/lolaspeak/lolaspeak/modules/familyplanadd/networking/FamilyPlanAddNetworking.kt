package com.lolaspeak.lolaspeak.modules.familyplanadd.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountRequest

class FamilyPlanAddNetworking(
    private val apiService: BackendService
) : FamilyPlanAddNetworkingInput {

    override suspend fun addFamilyPlanAccount(request: FamilyPlanAccountRequest): OkResponse? {
        return try {
            apiService.addFamilyPlanAccount(request)
        } catch (e: Exception) {
            null
        }
    }
}
