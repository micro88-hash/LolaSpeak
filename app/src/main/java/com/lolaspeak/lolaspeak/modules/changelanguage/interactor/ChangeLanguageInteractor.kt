package com.lolaspeak.lolaspeak.modules.changelanguage.interactor

import com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenterInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ChangeLanguageInteractor(
    private val presenter: ChangeLanguagePresenterInput,
    private val languagesNetworking: LanguagesNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput
) : ChangeLanguageInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        presenter.presentInterfaceLanguage(
            localStorage.currentLanguage,
            localStorage.currentLanguageName
        )
        presenter.presentNativeLanguage(
            localStorage.secondLanguage,
            localStorage.secondLanguageName
        )
    }

    override fun requestLanguagesScreen(screenType: LanguagesScreenType) {
        presenter.presentLanguagesScreen(screenType)
    }

    override fun deleteNativeLanguage() {
        launch(Dispatchers.IO) {
            val result = languagesNetworking.deleteSecondLanguage()
            if (result != null && result.ok) {
                localStorage.secondLanguage = ""
                localStorage.secondLanguageName = ""
                withContext(Dispatchers.Main) {
                    initialize()
                }
            }
        }
    }

    override fun close() {
        presenter.close()
    }
}
