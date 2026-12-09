package com.lolaspeak.lolaspeak.modules.changelanguage.activity

import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType

interface ChangeLanguageActivityInput {
    fun close()
    fun displayLanguagesScreen(screenType: LanguagesScreenType)
    fun displayInterfaceLanguage(languageCode: String, languageName: String)
    fun displayNativeLanguage(languageCode: String, languageName: String)
}
