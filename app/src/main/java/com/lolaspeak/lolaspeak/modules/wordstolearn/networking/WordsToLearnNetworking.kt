package com.lolaspeak.lolaspeak.modules.wordstolearn.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant

class WordsToLearnNetworking(
    private val apiService: NetworkApiService
) : WordsToLearnNetworkingInput {

    override suspend fun getWordsToLearn(
        useWordFromWidget: Boolean,
        model: NewOldTestVariant
    ): WordsToLearnDataResponse? {
        return (try {
            apiService.getWordsToLearn(
                if (useWordFromWidget) 1 else 0,
                model.toString()
            )
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getJourneyWordsToLearn(itemId: Int): WordsToLearnDataResponse? {
        return (try {
            apiService.getJourneyWordsToLearn(itemId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getAiWordsToLearn(aiContentId: Int): WordsToLearnDataResponse? {
        return (try {
            apiService.getAiWordsList(aiContentId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveJourneyWordsState(
        itemId: Int,
        request: JourneyWordsProgressRequest
    ): OkResponse? {
        return (try {
            apiService.saveJourneyWordsState(itemId, request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveSelectedWords(
        words: List<WordSelectionAnswer>,
        prepareBatch: Boolean
    ) {
        try {
            apiService.saveSelectedWords(SelectWordsRequest(words = words, prepareBatch = prepareBatch))
        } catch (e: Exception) {
        }
    }

    override suspend fun getDailyWordsWidgetData(): DailyWordsWidgetDataResponse? {
        return (try {
            apiService.getDailyWordsWidgetData()
        } catch (e: Exception) {
            null
        })
    }
}
