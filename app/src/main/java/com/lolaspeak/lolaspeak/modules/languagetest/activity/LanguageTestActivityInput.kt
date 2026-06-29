package com.lolaspeak.lolaspeak.modules.languagetest.activity

import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem
import java.util.List
interface LanguageTestActivityInput {

    fun close(): Unit
    fun displayGrammarPage(index: Int): Unit
    fun displayGrammarPages(grammarPages: List<GrammarTestItem>): Unit
    fun displayGrammarTest(): Unit
    fun displayGrammarTestHidden(): Unit
    fun displayGrammarTestInvitation(): Unit
    fun displayGrammarTestResult(levelToday: String, levelNext: String): Unit
    fun displayGrammarTestResultHidden(): Unit
    fun displayLexicalPage(index: Int): Unit
    fun displayLexicalPages(lexicalPages: List<LexicalTestItem>): Unit
    fun displayLexicalTest(): Unit
    fun displayLexicalTestInvitation(): Unit
    fun displayLexicalTestResult(quality: Int, percentage: String, seconds: Int): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayPrepareScreen(): Unit
    fun displayStartPracticeAfterResult(startPracticeAfter: Boolean): Unit
    fun displayStopLexicalTestTimer(): Unit
    fun displayTestCompletedActivityResult(): Unit
    fun displayVocabularyPage(index: Int): Unit
    fun displayVocabularyPages(vocabularyPages: List<VocabularyTestPage>): Unit
    fun displayVocabularyTestResult(vocabSizeToday: Int, vocabSizeNext: Int): Unit
    fun displayVocabularyTestResultHidden(): Unit
}
