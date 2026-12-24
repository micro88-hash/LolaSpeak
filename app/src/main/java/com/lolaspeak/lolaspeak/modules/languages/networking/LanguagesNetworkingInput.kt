package com.lolaspeak.lolaspeak.modules.languages.networking

import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse

interface LanguagesNetworkingInput {
    suspend fun getSelectedLanguages(): SelectedLanguagesResponse?
}
