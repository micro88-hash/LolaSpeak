package com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse
import kotlin.coroutines.Continuation
interface WordsCollectionListNetworkingInput {

    suspend fun getWordsCollectionsData(): Any
}
