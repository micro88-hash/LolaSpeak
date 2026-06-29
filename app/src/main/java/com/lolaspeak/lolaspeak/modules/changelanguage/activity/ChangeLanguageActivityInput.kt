package com.lolaspeak.lolaspeak.modules.changelanguage.activity

import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
interface ChangeLanguageActivityInput {

    fun close(): Unit
    fun displayInterfaceLanguage(languageCode: String, languageName: String): Unit
    fun displayLanguagesScreen(screenType: LanguagesScreenType): Unit
    fun displayNativeLanguage(languageCode: String, languageName: String): Unit
}
