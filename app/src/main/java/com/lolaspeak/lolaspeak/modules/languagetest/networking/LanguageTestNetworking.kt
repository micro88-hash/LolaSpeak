package com.lolaspeak.lolaspeak.modules.languagetest.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult

class LanguageTestNetworking(
    private val apiService: BackendService,
) : LanguageTestNetworkingInput {

    override suspend fun getVocabularyTestData(): VocabularyTestDataResponse? {
        return (try {
            apiService.getVocabularyTestData()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveVocabularyTestResult(result: VocabularyTestResult) {
        try {
            apiService.saveVocabularyTestResult(result)
        } catch (e: Exception) {
        }
    }

    override suspend fun getGrammarTestData(): GrammarTestDataResponse? {
        return (try {
            apiService.getGrammarTestData()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveTestResult(row: com.lolaspeak.lolaspeak.database.entity.languagetest.LanguageTestResultRow): Long? =
        try {
            apiService.saveLanguageTestResult(row)
        } catch (e: Exception) {
            android.util.Log.w("LanguageTest", "saving the test result failed", e)
            null
        }

    override suspend fun getLexicalTestData(): LexicalTestDataResponse? {
        return (try {
            apiService.getLexicalTestData()
        } catch (e: Exception) {
            null
        })
    }
}
