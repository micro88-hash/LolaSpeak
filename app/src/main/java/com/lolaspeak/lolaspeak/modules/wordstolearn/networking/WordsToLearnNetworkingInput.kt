package com.lolaspeak.lolaspeak.modules.wordstolearn.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import java.util.List
import kotlin.Unit
import kotlin.coroutines.Continuation
interface WordsToLearnNetworkingInput {

    suspend fun getAiWordsToLearn(i: Int): Any
    suspend fun getDailyWordsWidgetData(): Any
    suspend fun getJourneyWordsToLearn(i: Int): Any
    suspend fun getWordsToLearn(z: Boolean, newOldTestVariant: NewOldTestVariant): Any
    suspend fun saveJourneyWordsState(i: Int, journeyWordsProgressRequest: JourneyWordsProgressRequest): Any
    suspend fun saveSelectedWords(list: List<WordSelectionAnswer>, z: Boolean): Any
}
