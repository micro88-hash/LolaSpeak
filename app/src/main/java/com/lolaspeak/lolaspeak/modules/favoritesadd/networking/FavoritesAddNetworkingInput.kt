package com.lolaspeak.lolaspeak.modules.favoritesadd.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse

interface FavoritesAddNetworkingInput {
    suspend fun addWordToFavorites(id: Int): OkResponse?
    suspend fun addWordToCollection(packId: Int, wordId: Int): OkResponse?
    suspend fun deleteWordFromFavorites(wordId: Int): OkResponse?
    suspend fun deleteWordFromCollection(packId: Int, wordId: Int): OkResponse?
    suspend fun sentenceToWords(sentence: String, phraseId: Int?, englishLevel: String?): SentenceToWordsResponse?
}
