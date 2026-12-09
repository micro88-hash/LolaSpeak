package com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse

class WordsCollectionListNetworking(
    private val apiService: BackendService
) : WordsCollectionListNetworkingInput {

    override suspend fun getWordsCollectionsData(): WordsCollectionsDataResponse? {
        return try {
            apiService.getWordsCollectionsData()
        } catch (e: Exception) {
            null
        }
    }
}
