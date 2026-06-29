package com.lolaspeak.lolaspeak.modules.changelanguage.presenter

import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivityInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import java.lang.ref.WeakReference
class ChangeLanguagePresenter : ChangeLanguagePresenterInput {
    private var xi: ,
    fun ChangeLanguagePresenter(activity: WeakReference<ChangeLanguageActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val changeLanguageActivityInput: ChangeLanguageActivityInput = activity.get()
        if (changeLanguageActivityInput != null) {
        changeLanguageActivityInput.close()
    }
    fun presentLanguagesScreen(screenType: LanguagesScreenType): Unit {
        val changeLanguageActivityInput: ChangeLanguageActivityInput = activity.get()
        if (changeLanguageActivityInput != null) {
        changeLanguageActivityInput.displayLanguagesScreen(screenType)
    }
    fun presentInterfaceLanguage(languageCode: String, languageName: String): Unit {
        val changeLanguageActivityInput: ChangeLanguageActivityInput = activity.get()
        if (changeLanguageActivityInput != null) {
        changeLanguageActivityInput.displayInterfaceLanguage(languageCode, languageName)
    }
    fun presentNativeLanguage(languageCode: String, languageName: String): Unit {
        val changeLanguageActivityInput: ChangeLanguageActivityInput = activity.get()
        if (changeLanguageActivityInput != null) {
        changeLanguageActivityInput.displayNativeLanguage(languageCode, languageName)
    }
}
