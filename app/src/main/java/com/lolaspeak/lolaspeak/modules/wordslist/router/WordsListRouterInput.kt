package com.lolaspeak.lolaspeak.modules.wordslist.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import java.util.List
interface WordsListRouterInput {

    fun close(): Unit
    fun openDailyWordsWidgetModal(): Unit
    fun openFirstWordsFeedbackModal(packId: Int): Unit
    fun openFiveStarRateModal(): Unit
    fun openPaywall(): Unit
    fun openRenameCollection(launcher: ActivityResultLauncher<Intent>, packId: Int, packTitle: String, packEmoji: String): Unit
    fun openSortModal(sortOptions: List<SortKindItem>): Unit
    fun openWinbackOffer(): Unit
    fun openWordInReviewHint(): Unit
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, packId: Int, difficulty: String, wordsCount: Int): Unit
    fun openWordsUserPackMenuModal(): Unit
}
