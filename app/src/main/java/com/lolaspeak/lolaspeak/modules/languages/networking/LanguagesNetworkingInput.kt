package com.lolaspeak.lolaspeak.modules.languages.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import kotlin.Unit
import kotlin.coroutines.Continuation
interface LanguagesNetworkingInput {

    suspend fun deleteSecondLanguage(): Any
    suspend fun getSelectedLanguages(): Any
    suspend fun getSupportedLanguages(): Any
    suspend fun saveLanguage(i: Int, z: Boolean): Any
    suspend fun saveSecondLanguage(i: Int): Any
}
