package com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse
import kotlin.coroutines.Continuation
interface WordsCollectionDataNetworkingInput {

    suspend fun createWordsUserPack(wordsUserPackDataRequest: WordsUserPackDataRequest): Any
    suspend fun updateWordsUserPack(i: Int, wordsUserPackDataRequest: WordsUserPackDataRequest): Any
}
