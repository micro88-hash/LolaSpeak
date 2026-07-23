package com.lolaspeak.lolaspeak.modules.languages.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.languages.LanguageRequest
import com.lolaspeak.lolaspeak.networking.model.languages.SecondLanguageRequest
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse

class LanguagesNetworking(
    private val apiService: NetworkApiService
) : LanguagesNetworkingInput {

    override suspend fun getSupportedLanguages(): SupportedLanguagesResponse? {
        return try {
            apiService.getSupportedLanguages()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun getSelectedLanguages(): SelectedLanguagesResponse? {
        return try {
            apiService.getSelectedLanguages()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun saveLanguage(currentLanguageId: Int, isFirstStart: Boolean) {
        try {
            apiService.saveLanguage(
                LanguageRequest(
                    language = currentLanguageId,
                    setOnboardingFinished = !isFirstStart
                )
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun saveSecondLanguage(currentLanguageId: Int) {
        try {
            apiService.saveSecondLanguage(SecondLanguageRequest(secondLanguage = currentLanguageId))
        } catch (_: Exception) {
        }
    }

    override suspend fun deleteSecondLanguage(): OkResponse? {
        return try {
            apiService.deleteSecondLanguage()
        } catch (_: Exception) {
            null
        }
    }
}
