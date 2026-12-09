package com.lolaspeak.lolaspeak.modules.familyplanlist.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse

class FamilyPlanListNetworking(
    private val apiService: BackendService
) : FamilyPlanListNetworkingInput {

    override suspend fun getFamilyplanData(): FamilyPlanDataResponse? {
        return try {
            apiService.getFamilyplanData()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun deleteFamilyPlanAccount(id: Int): OkResponse? {
        return try {
            apiService.deleteFamilyPlanAccount(id)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
