package com.lolaspeak.lolaspeak.modules.journeysettings.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypesResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest

interface JourneySettingsNetworkingInput {

    suspend fun getJourneyItemTypes(): JourneyItemTypesResponse?
    suspend fun saveJourneyItemTypes(request: JourneySaveItemTypesRequest): OkResponse?
}
