package com.lolaspeak.lolaspeak.modules.changelanguage.interactor

import com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenterInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class ChangeLanguageInteractor : ChangeLanguageInteractorInput, CoroutineScope {
    private var xi: ,
    private val languagesNetworking: LanguagesNetworkingInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: ChangeLanguagePresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun ChangeLanguageInteractor(presenter: ChangeLanguagePresenterInput, languagesNetworking: LanguagesNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        languagesNetworking = languagesNetworking
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
    }
    fun initialize(): Unit {
        val changeLanguagePresenterInput: ChangeLanguagePresenterInput = presenter
        val currentLanguage: String = localStorage.getCurrentLanguage()
        Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)")
        val currentLanguageName: String = localStorage.getCurrentLanguageName()
        Intrinsics.checkNotNullExpressionValue(currentLanguageName, "getCurrentLanguageName(...)")
        changeLanguagePresenterInput.presentInterfaceLanguage(currentLanguage, currentLanguageName)
        val changeLanguagePresenterInput2: ChangeLanguagePresenterInput = presenter
        val secondLanguage: String = localStorage.getSecondLanguage()
        Intrinsics.checkNotNullExpressionValue(secondLanguage, "getSecondLanguage(...)")
        val secondLanguageName: String = localStorage.getSecondLanguageName()
        Intrinsics.checkNotNullExpressionValue(secondLanguageName, "getSecondLanguageName(...)")
        changeLanguagePresenterInput2.presentNativeLanguage(secondLanguage, secondLanguageName)
    }
    fun requestLanguagesScreen(screenType: LanguagesScreenType): Unit {
        presenter.presentLanguagesScreen(screenType)
    }
    fun deleteNativeLanguage(): Unit {
        launch(this, Dispatchers.getIO(), null, ChangeLanguageInteractor$deleteNativeLanguage$1(this, null), 2, null)
    }
    fun close(): Unit {
        presenter.close()
    }
}
