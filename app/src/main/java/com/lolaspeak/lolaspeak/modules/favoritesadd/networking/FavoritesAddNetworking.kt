package com.lolaspeak.lolaspeak.modules.favoritesadd.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.AddWordToCollectionRequest
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsRequest
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse

class FavoritesAddNetworking(
    private val apiService: NetworkApiService
) : FavoritesAddNetworkingInput {

    override suspend fun addWordToFavorites(id: Int): OkResponse? {
        return try {
            apiService.addWordToFavorites(id)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun addWordToCollection(packId: Int, wordId: Int): OkResponse? {
        return try {
            apiService.addWordToCollection(packId, AddWordToCollectionRequest(wordId))
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun deleteWordFromFavorites(wordId: Int): OkResponse? {
        return try {
            apiService.deleteWordFromFavorites(wordId)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun deleteWordFromCollection(packId: Int, wordId: Int): OkResponse? {
        return try {
            apiService.deleteWordFromCollection(packId, wordId)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun sentenceToWords(
        sentence: String,
        phraseId: Int?,
        englishLevel: String?
    ): SentenceToWordsResponse? {
        return try {
            apiService.sentenceToWords(
                SentenceToWordsRequest(
                    sentence,
                    phraseId,
                    englishLevel
                )
            )
        } catch (e: Exception) {
            null
        }
    }
}
