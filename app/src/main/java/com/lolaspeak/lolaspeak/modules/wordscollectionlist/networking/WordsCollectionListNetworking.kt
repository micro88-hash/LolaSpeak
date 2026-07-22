package com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse

class WordsCollectionListNetworking(
    private val apiService: NetworkApiService
) : WordsCollectionListNetworkingInput {

    override suspend fun getWordsCollectionsData(): WordsCollectionsDataResponse? {
        return try {
            apiService.getWordsCollectionsData()
        } catch (e: Exception) {
            null
        }
    }
}
