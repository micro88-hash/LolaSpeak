package com.lolaspeak.lolaspeak.modules.phrasepacklist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePacksResponse

class PhrasePackListNetworking(
    private val apiService: NetworkApiService
) : PhrasePackListNetworkingInput {

    override suspend fun getPhrasePacks(): PhrasePacksResponse? {
        return try {
            apiService.getPhrasePacks()
        } catch (e: Exception) {
            null
        }
    }
}
