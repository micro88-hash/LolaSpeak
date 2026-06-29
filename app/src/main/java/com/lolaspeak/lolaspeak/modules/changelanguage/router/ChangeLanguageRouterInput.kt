package com.lolaspeak.lolaspeak.modules.changelanguage.router

import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
interface ChangeLanguageRouterInput {

    fun close(): Unit
    fun openLanguagesScreen(screenType: LanguagesScreenType): Unit
}
