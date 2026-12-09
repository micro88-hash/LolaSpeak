package com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse

interface WordsCollectionListNetworkingInput {
    suspend fun getWordsCollectionsData(): WordsCollectionsDataResponse?
}
