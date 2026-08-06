package com.lolaspeak.lolaspeak.modules.journeysettings.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypesResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest

class JourneySettingsNetworking(
    private val apiService: BackendService
) : JourneySettingsNetworkingInput {

    override suspend fun getJourneyItemTypes(): JourneyItemTypesResponse? {
        return try {
            apiService.getJourneyItemTypes()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveJourneyItemTypes(request: JourneySaveItemTypesRequest): OkResponse? {
        return try {
            apiService.saveJourneyItemTypes(request)
        } catch (e: Exception) {
            null
        }
    }
}
