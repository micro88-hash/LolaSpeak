package com.lolaspeak.lolaspeak.modules.languagetest.networking

import com.lolaspeak.lolaspeak.database.entity.languagetest.LanguageTestResultRow
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult

interface LanguageTestNetworkingInput {
    suspend fun getVocabularyTestData(): VocabularyTestDataResponse?
    suspend fun saveVocabularyTestResult(result: VocabularyTestResult)
    suspend fun getGrammarTestData(): GrammarTestDataResponse?
    suspend fun getLexicalTestData(): LexicalTestDataResponse?
    /** Saves the run in the local DB; returns its id, or null when saving failed. */
    suspend fun saveTestResult(row: LanguageTestResultRow): Long?
}
