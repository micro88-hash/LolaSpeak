package com.lolaspeak.lolaspeak.modules.changelanguage.presenter

import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
interface ChangeLanguagePresenterInput {

    fun close(): Unit
    fun presentInterfaceLanguage(languageCode: String, languageName: String): Unit
    fun presentLanguagesScreen(screenType: LanguagesScreenType): Unit
    fun presentNativeLanguage(languageCode: String, languageName: String): Unit
}
