package com.lolaspeak.lolaspeak.modules.custompractice.interactor

import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice

interface CustomPracticeInteractorInput {
    fun checkNewPageNeeded(lastVisibleItemPosition: Int)
    fun close()
    fun initialize()
    fun onHistoryButtonClicked()
    fun onHistoryScrolledUp()
    fun onKeyboardShown()
    fun onPromptItemClicked(item: SearchPromptItem)
    fun requestClearText()
    fun requestCurrentPageUpdate()
    fun requestGrammarNextPractice(nextPractice: GrammarNextPractice)
    fun requestLastGeneratedAiContent()
    fun requestSearchHistoryItem(item: SearchHistoryItem)
    fun requestSearchQuerySubmit(text: String)
    fun requestSelectedWordsPractice(wordsToLearnList: List<Int>)
    fun searchTextChanged(text: String)
    fun selectedTabChanged(position: Int)
    fun updateAfterPaywall()
}
