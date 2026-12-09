package com.lolaspeak.lolaspeak.modules.wordslist.interactor

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem

interface WordsListInteractorInput {
    fun initialize()
    fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean)
    fun close()
    fun requestPlay(position: Int)
    fun requestStop()
    fun requestAudioFinished()
    fun requestSortModal()
    fun requestSort(sortKind: SortKind)
    fun requestWordsPractice()
    fun requestFeedback(packId: Int?, words: List<Int>?)
    fun sendFiveStarRateResult(result: Int)
    fun showFeedback()
    fun trackDailyWordsWidgetModalResult(result: Boolean)
    fun requestDeleteItem(position: Int)
    fun wordItemClicked(item: WordListItem)
    fun requestWordsUserPackMenuModal()
    fun requestDeleteCollectionAlert()
    fun requestDeleteCollection()
    fun requestRenameCollection()
    fun requestCollectionDataUpdate(newTitle: String, newEmoji: String)
    fun wordsTimerFinished()
}
