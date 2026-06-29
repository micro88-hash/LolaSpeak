package com.lolaspeak.lolaspeak.modules.journeysettings.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypesResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest
import kotlin.coroutines.Continuation
interface JourneySettingsNetworkingInput {

    suspend fun getJourneyItemTypes(): Any
    suspend fun saveJourneyItemTypes(journeySaveItemTypesRequest: JourneySaveItemTypesRequest): Any
}
