package com.lolaspeak.lolaspeak.modules.journeysectionslist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsResponse

class JourneySectionsListNetworking(
    private val apiService: NetworkApiService
) : JourneySectionsListNetworkingInput {

    override suspend fun getJourneySections(): JourneySectionsResponse? {
        return try {
            apiService.getJourneysSections()
        } catch (e: Exception) {
            null
        }
    }
}
