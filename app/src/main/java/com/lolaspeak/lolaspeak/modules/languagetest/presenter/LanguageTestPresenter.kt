package com.lolaspeak.lolaspeak.modules.languagetest.presenter

import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem
import java.lang.ref.WeakReference
import java.util.List
class LanguageTestPresenter : LanguageTestPresenterInput {
    private var k: ,
    fun LanguageTestPresenter(activity: WeakReference<LanguageTestActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayLoaderState(visible)
    }
    fun presentVocabularyPages(vocabularyPages: List<VocabularyTestPage>): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayVocabularyPages(vocabularyPages)
    }
    fun presentVocabularyPage(index: Int): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayVocabularyPage(index)
    }
    fun presentVocabularyTestResult(vocabSizeToday: Int, vocabSizeNext: Int): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayVocabularyTestResult(vocabSizeToday, vocabSizeNext)
    }
    fun presentVocabularyTestResultHidden(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayVocabularyTestResultHidden()
    }
    fun presentStartPracticeAfterResult(startPracticeAfter: Boolean): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayStartPracticeAfterResult(startPracticeAfter)
    }
    fun presentTestCompletedActivityResult(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayTestCompletedActivityResult()
    }
    fun presentPrepareScreen(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayPrepareScreen()
    }
    fun presentGrammarPages(grammarPages: List<GrammarTestItem>): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayGrammarPages(grammarPages)
    }
    fun presentGrammarTestInvitation(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayGrammarTestInvitation()
    }
    fun presentGrammarTest(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayGrammarTest()
    }
    fun presentGrammarTestHidden(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayGrammarTestHidden()
    }
    fun presentGrammarTestResultHidden(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayGrammarTestResultHidden()
    }
    fun presentGrammarPage(index: Int): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayGrammarPage(index)
    }
    fun presentGrammarTestResult(levelToday: String, levelNext: String): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayGrammarTestResult(levelToday, levelNext)
    }
    fun presentLexicalPages(lexicalPages: List<LexicalTestItem>): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayLexicalPages(lexicalPages)
    }
    fun presentLexicalTestInvitation(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayLexicalTestInvitation()
    }
    fun presentLexicalTest(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayLexicalTest()
    }
    fun presentLexicalPage(index: Int): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayLexicalPage(index)
    }
    fun presentStopLexicalTestTimer(): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayStopLexicalTestTimer()
    }
    fun presentLexicalTestResult(quality: Int, percentage: String, seconds: Int): Unit {
        val languageTestActivityInput: LanguageTestActivityInput = activity.get()
        if (languageTestActivityInput != null) {
        languageTestActivityInput.displayLexicalTestResult(quality, percentage, seconds)
    }
}
