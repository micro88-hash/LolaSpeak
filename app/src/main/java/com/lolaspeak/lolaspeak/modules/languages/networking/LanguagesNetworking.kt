package com.lolaspeak.lolaspeak.modules.languages.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse

class LanguagesNetworking(
    private val apiService: BackendService
) : LanguagesNetworkingInput {

    override suspend fun getSelectedLanguages(): SelectedLanguagesResponse? {
        return try {
            apiService.getSelectedLanguages()
        } catch (_: Exception) {
            null
        }
    }
}
