package com.lolaspeak.lolaspeak.modules.changelanguage.interactor

import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
interface ChangeLanguageInteractorInput {

    fun close(): Unit
    fun deleteNativeLanguage(): Unit
    fun initialize(): Unit
    fun requestLanguagesScreen(screenType: LanguagesScreenType): Unit
}
