package com.lolaspeak.lolaspeak.modules.wordslist.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface WordsListRouterInput {
    fun close()
    fun openSortModal(sortOptions: List<SortKindItem>)
    fun openWordsPractice(
        launcher: ActivityResultLauncher<Intent>,
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        packId: Int,
        difficulty: String,
        wordsCount: Int
    )
    fun openFiveStarRateModal()
    fun openFirstWordsFeedbackModal(packId: Int)
    fun openDailyWordsWidgetModal()
    fun openWordInReviewHint()
    fun openWordsUserPackMenuModal()
    fun openRenameCollection(
        launcher: ActivityResultLauncher<Intent>,
        packId: Int,
        packTitle: String,
        packEmoji: String
    )
    fun openPaywall()
    fun openWinbackOffer()
}
