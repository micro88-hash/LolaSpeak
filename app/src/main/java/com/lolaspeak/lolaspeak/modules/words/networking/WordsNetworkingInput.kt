package com.lolaspeak.lolaspeak.modules.words.networking

import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse
import kotlin.Unit
import kotlin.coroutines.Continuation
interface WordsNetworkingInput {

    suspend fun getWordsData(): Any
    suspend fun getWordsUpdateData(): Any
    suspend fun saveDailyWordsCount(i: Int): Any
    suspend fun sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData: UnspeakableItemFeedbackRequestData): Any
}
