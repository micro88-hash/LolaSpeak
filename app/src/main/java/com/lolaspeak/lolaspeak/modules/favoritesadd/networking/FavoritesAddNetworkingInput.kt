package com.lolaspeak.lolaspeak.modules.favoritesadd.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse
import kotlin.coroutines.Continuation
interface FavoritesAddNetworkingInput {

    suspend fun addWordToCollection(i: Int, i2: Int): Any
    suspend fun addWordToFavorites(i: Int): Any
    suspend fun deleteWordFromCollection(i: Int, i2: Int): Any
    suspend fun deleteWordFromFavorites(i: Int): Any
    suspend fun sentenceToWords(str: String, num: Integer, str2: String): Any
}
