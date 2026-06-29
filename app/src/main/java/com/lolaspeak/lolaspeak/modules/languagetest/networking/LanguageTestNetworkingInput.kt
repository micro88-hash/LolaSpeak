package com.lolaspeak.lolaspeak.modules.languagetest.networking

import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult
import kotlin.Unit
import kotlin.coroutines.Continuation
interface LanguageTestNetworkingInput {

    suspend fun getGrammarTestData(): Any
    suspend fun getLexicalTestData(): Any
    suspend fun getVocabularyTestData(): Any
    suspend fun saveVocabularyTestResult(vocabularyTestResult: VocabularyTestResult): Any
}
