package com.lolaspeak.lolaspeak.modules.wordslist.networking

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse

interface WordsListNetworkingInput {
    suspend fun getInProgressWords(sortKind: SortKind): WordsInProgressPackResponse?
    suspend fun getCompletedWords(sortKind: SortKind): WordsCompletedPackResponse?
    suspend fun getBuiltInWordsPack(packId: Int, sortKind: SortKind): WordsBuiltInPackResponse?
    suspend fun getFavoriteWordsPack(sortKind: SortKind): WordsUserPackResponse?
    suspend fun getUserWordsPack(packId: Int, sortKind: SortKind): WordsUserPackResponse?
    suspend fun sendUnspeakableItemFeedback(data: UnspeakableItemFeedbackRequestData)
    suspend fun deleteWordFromFavorites(wordId: Int): OkResponse?
    suspend fun deleteWordFromCollection(packId: Int, wordId: Int): OkResponse?
    suspend fun deleteCollection(packId: Int): OkResponse?
}
