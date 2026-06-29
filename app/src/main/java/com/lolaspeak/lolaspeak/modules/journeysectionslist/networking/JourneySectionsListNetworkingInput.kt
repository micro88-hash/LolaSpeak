package com.lolaspeak.lolaspeak.modules.journeysectionslist.networking

import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsResponse
import kotlin.coroutines.Continuation
interface JourneySectionsListNetworkingInput {

    suspend fun getJourneySections(): Any
}
