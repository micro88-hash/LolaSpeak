package com.lolaspeak.lolaspeak.modules.custompractice.interactor

import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import java.util.List
interface CustomPracticeInteractorInput {

    fun checkNewPageNeeded(lastVisibleItemPosition: Int): Unit
    fun close(): Unit
    fun initialize(): Unit
    fun onHistoryButtonClicked(): Unit
    fun onHistoryScrolledUp(): Unit
    fun onKeyboardShown(): Unit
    fun onPromptItemClicked(item: SearchPromptItem): Unit
    fun requestClearText(): Unit
    fun requestCurrentPageUpdate(): Unit
    fun requestGrammarNextPractice(nextPractice: GrammarNextPractice): Unit
    fun requestLastGeneratedAiContent(): Unit
    fun requestSearchHistoryItem(item: SearchHistoryItem): Unit
    fun requestSearchQuerySubmit(text: String): Unit
    fun requestSelectedWordsPractice(wordsToLearnList: List<Integer>): Unit
    fun searchTextChanged(text: String): Unit
    fun selectedTabChanged(position: Int): Unit
    fun updateAfterPaywall(): Unit
}
