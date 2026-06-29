package com.lolaspeak.lolaspeak.modules.languagetest.presenter

import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem
import java.util.List
interface LanguageTestPresenterInput {

    fun close(): Unit
    fun presentGrammarPage(index: Int): Unit
    fun presentGrammarPages(grammarPages: List<GrammarTestItem>): Unit
    fun presentGrammarTest(): Unit
    fun presentGrammarTestHidden(): Unit
    fun presentGrammarTestInvitation(): Unit
    fun presentGrammarTestResult(levelToday: String, levelNext: String): Unit
    fun presentGrammarTestResultHidden(): Unit
    fun presentLexicalPage(index: Int): Unit
    fun presentLexicalPages(lexicalPages: List<LexicalTestItem>): Unit
    fun presentLexicalTest(): Unit
    fun presentLexicalTestInvitation(): Unit
    fun presentLexicalTestResult(quality: Int, percentage: String, seconds: Int): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentPrepareScreen(): Unit
    fun presentStartPracticeAfterResult(startPracticeAfter: Boolean): Unit
    fun presentStopLexicalTestTimer(): Unit
    fun presentTestCompletedActivityResult(): Unit
    fun presentVocabularyPage(index: Int): Unit
    fun presentVocabularyPages(vocabularyPages: List<VocabularyTestPage>): Unit
    fun presentVocabularyTestResult(vocabSizeToday: Int, vocabSizeNext: Int): Unit
    fun presentVocabularyTestResultHidden(): Unit
}
