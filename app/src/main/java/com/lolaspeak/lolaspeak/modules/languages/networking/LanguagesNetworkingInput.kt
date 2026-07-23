package com.lolaspeak.lolaspeak.modules.languages.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse

interface LanguagesNetworkingInput {
    suspend fun getSupportedLanguages(): SupportedLanguagesResponse?
    suspend fun getSelectedLanguages(): SelectedLanguagesResponse?
    suspend fun saveLanguage(currentLanguageId: Int, isFirstStart: Boolean)
    suspend fun saveSecondLanguage(currentLanguageId: Int)
    suspend fun deleteSecondLanguage(): OkResponse?
}
