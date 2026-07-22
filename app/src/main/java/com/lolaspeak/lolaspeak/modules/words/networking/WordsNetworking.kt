package com.lolaspeak.lolaspeak.modules.words.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.main.DailyWordsCountRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse

class WordsNetworking(
    private val apiService: NetworkApiService
) : WordsNetworkingInput {

    override suspend fun getWordsData(): WordsDataResponse? {
        return try {
            apiService.getWordsData()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getWordsUpdateData(): WordsUpdateDataResponse? {
        return try {
            apiService.getWordsUpdateData()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveDailyWordsCount(wordsCount: Int): Boolean {
        return try {
            apiService.saveDailyWordsCount(DailyWordsCountRequest(wordsCount))
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun sendUnspeakableItemFeedback(data: UnspeakableItemFeedbackRequestData) {
        try {
            apiService.sendUnspeakableItemFeedback(data)
        } catch (e: Exception) {
        }
    }
}
