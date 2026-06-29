package com.lolaspeak.lolaspeak.modules.wordslist.networking

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse
import kotlin.Unit
import kotlin.coroutines.Continuation
interface WordsListNetworkingInput {

    suspend fun deleteCollection(i: Int): Any
    suspend fun deleteWordFromCollection(i: Int, i2: Int): Any
    suspend fun deleteWordFromFavorites(i: Int): Any
    suspend fun getBuiltInWordsPack(i: Int, sortKind: SortKind): Any
    suspend fun getCompletedWords(sortKind: SortKind): Any
    suspend fun getFavoriteWordsPack(sortKind: SortKind): Any
    suspend fun getInProgressWords(sortKind: SortKind): Any
    suspend fun getUserWordsPack(i: Int, sortKind: SortKind): Any
    suspend fun sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData: UnspeakableItemFeedbackRequestData): Any
}
