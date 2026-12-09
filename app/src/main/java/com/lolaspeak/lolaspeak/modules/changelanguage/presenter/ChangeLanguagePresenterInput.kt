package com.lolaspeak.lolaspeak.modules.changelanguage.presenter

import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType

interface ChangeLanguagePresenterInput {
    fun close()
    fun presentLanguagesScreen(screenType: LanguagesScreenType)
    fun presentInterfaceLanguage(languageCode: String, languageName: String)
    fun presentNativeLanguage(languageCode: String, languageName: String)
}
