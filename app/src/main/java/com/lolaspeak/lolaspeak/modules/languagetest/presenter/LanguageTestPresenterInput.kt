package com.lolaspeak.lolaspeak.modules.languagetest.presenter

import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem

interface LanguageTestPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentVocabularyPages(vocabularyPages: List<VocabularyTestPage>)
    fun presentVocabularyPage(index: Int)
    fun presentVocabularyTestResult(vocabSizeToday: Int, vocabSizeNext: Int)
    fun presentVocabularyTestResultHidden()
    fun presentStartPracticeAfterResult(startPracticeAfter: Boolean)
    fun presentTestCompletedActivityResult()
    fun presentPrepareScreen()
    fun presentGrammarPages(grammarPages: List<GrammarTestItem>)
    fun presentGrammarTestInvitation()
    fun presentGrammarTest()
    fun presentGrammarTestHidden()
    fun presentGrammarTestResultHidden()
    fun presentGrammarPage(index: Int)
    fun presentGrammarTestResult(levelToday: String, levelNext: String)
    fun presentLexicalPages(lexicalPages: List<LexicalTestItem>)
    fun presentLexicalTestInvitation()
    fun presentLexicalTest()
    fun presentLexicalPage(index: Int)
    fun presentStopLexicalTestTimer()
    fun presentLexicalTestResult(quality: Int, percentage: String, seconds: Int)
}
