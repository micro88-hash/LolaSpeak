package com.lolaspeak.lolaspeak.modules.changelanguage.presenter

import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivityInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import java.lang.ref.WeakReference

class ChangeLanguagePresenter(
    private val activity: WeakReference<ChangeLanguageActivityInput>
) : ChangeLanguagePresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLanguagesScreen(screenType: LanguagesScreenType) {
        activity.get()?.displayLanguagesScreen(screenType)
    }

    override fun presentInterfaceLanguage(languageCode: String, languageName: String) {
        activity.get()?.displayInterfaceLanguage(languageCode, languageName)
    }

    override fun presentNativeLanguage(languageCode: String, languageName: String) {
        activity.get()?.displayNativeLanguage(languageCode, languageName)
    }
}
