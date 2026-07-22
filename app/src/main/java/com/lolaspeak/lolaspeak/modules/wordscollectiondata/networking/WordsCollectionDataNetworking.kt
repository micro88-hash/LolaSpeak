package com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse

class WordsCollectionDataNetworking(
    private val apiService: NetworkApiService
) : WordsCollectionDataNetworkingInput {

    override suspend fun createWordsUserPack(request: WordsUserPackDataRequest): WordsUserPackDataResponse? {
        return (try {
            apiService.createWordsUserPack(request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun updateWordsUserPack(
        packId: Int,
        request: WordsUserPackDataRequest
    ): WordsUserPackDataResponse? {
        return (try {
            apiService.updateWordsUserPack(packId, request)
        } catch (e: Exception) {
            null
        })
    }
}
