package com.lolaspeak.lolaspeak.modules.languagetest.networking

import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult

interface LanguageTestNetworkingInput {
    suspend fun getVocabularyTestData(): VocabularyTestDataResponse?
    suspend fun saveVocabularyTestResult(result: VocabularyTestResult)
    suspend fun getGrammarTestData(): GrammarTestDataResponse?
    suspend fun getLexicalTestData(): LexicalTestDataResponse?
}
