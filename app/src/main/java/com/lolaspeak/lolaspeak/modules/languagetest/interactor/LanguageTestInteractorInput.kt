package com.lolaspeak.lolaspeak.modules.languagetest.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel
import java.util.List
interface LanguageTestInteractorInput {

    fun initialize(): Unit
    fun onGrammarResultReceived(itemId: Int, result: Boolean): Unit
    fun onLexicalResultReceived(itemId: Int, result: Boolean): Unit
    fun onSelectionChanged(level: VocabularyTestWordsLevel, items: List<FirstLaunchListItem>): Unit
    fun requestLexicalTestResult(seconds: Int): Unit
    fun requestNextPage(): Unit
    fun requestSkipPage(): Unit
    fun requestToClose(): Unit
}
