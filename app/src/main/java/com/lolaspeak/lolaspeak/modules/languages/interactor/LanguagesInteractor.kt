package com.lolaspeak.lolaspeak.modules.languages.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
import com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LanguagesInteractor(
    private val presenter: LanguagesPresenterInput,
    private val languagesNetworking: LanguagesNetworkingInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val screenType: LanguagesScreenType,
    private val showSkip: Boolean
) : LanguagesInteractorInput, CoroutineScope by MainScope() {

    private var languageList: MutableList<FirstLaunchListItem> = ArrayList()
    private var currentLanguageItem: FirstLaunchListItem? = null
    private val savingInProgress = AtomicBoolean(false)

    override fun initialize(userLanguages: List<String>) {
        prepareInitialData(userLanguages)
    }

    private fun prepareInitialData(userLanguages: List<String>) {
        presenter.presentSkipButtonState(showSkip)
        presenter.presentHeadersAndList(screenType)
        launch(Dispatchers.IO) {
            val supportedLanguagesResponse = languagesNetworking.getSupportedLanguages()
            val userLanguagesMutable = userLanguages.toMutableList()
            if (userLanguagesMutable.size > 1) {
                userLanguagesMutable.remove("en")
            }
            if (supportedLanguagesResponse != null) {
                val currentLanguageIso = if (screenType == LanguagesScreenType.NATIVE_LANGUAGE) {
                    val stored = localStorage.secondLanguage
                    if (stored.isEmpty()) {
                        userLanguagesMutable.firstOrNull() ?: ""
                    } else {
                        stored
                    }
                } else {
                    val stored = localStorage.currentLanguage
                    if (stored.isEmpty()) {
                        userLanguagesMutable.firstOrNull() ?: "en"
                    } else {
                        stored
                    }
                }
                val preferredLanguages = supportedLanguagesResponse.data
                    .filter { userLanguagesMutable.contains(it.iso) }
                    .sortedBy { userLanguagesMutable.indexOf(it.iso) }
                    .map { UserLanguageHelper.createListItem(it, currentLanguageIso) }
                val otherLanguages = supportedLanguagesResponse.data
                    .filter { !userLanguagesMutable.contains(it.iso) }
                    .map { UserLanguageHelper.createListItem(it, currentLanguageIso) }
                languageList = (preferredLanguages + otherLanguages).toMutableList()
                if (screenType == LanguagesScreenType.NATIVE_LANGUAGE) {
                    languageList.removeAll { it.value == "en" }
                }
                currentLanguageItem = languageList.find { it.selected }
                val selected = currentLanguageItem
                if (selected != null) {
                    languageList.remove(selected)
                    languageList.add(0, selected)
                }
                if (screenType == LanguagesScreenType.NATIVE_LANGUAGE) {
                    val otherItem = UserLanguageHelper.createOtherLanguageItem(
                        selected = currentLanguageItem == null
                    )
                    languageList.add(otherItem)
                    if (currentLanguageItem == null) {
                        currentLanguageItem = otherItem
                    }
                }
            }
            withContext(Dispatchers.Main) {
                if (screenType == LanguagesScreenType.FIRST_LAUNCH) {
                    // First launch: the "What's your native language?" screen is not shown. The device
                    // language is used when the app supports it, otherwise English.
                    currentLanguageItem = currentLanguageItem
                        ?: languageList.firstOrNull { it.value == "en" }
                        ?: UserLanguageHelper.createListItem(UsersLanguage(ENGLISH_ID, "en", "English", null), "en")
                    requestApply()
                    return@withContext
                }
                presenter.presentContinueButtonEnabledState(currentLanguageItem != null)
                presenter.presentLanguages(languageList)
            }
        }
    }

    override fun chooseLanguage(item: FirstLaunchListItem) {
        currentLanguageItem = item
        languageList = languageList
            .map { it.copy(selected = it.value == item.value) }
            .toMutableList()
        presenter.presentContinueButtonEnabledState(currentLanguageItem != null)
        presenter.presentLanguages(languageList)
    }

    override fun requestApply() {
        if (savingInProgress.get()) return
        val item = currentLanguageItem ?: return
        val isFirstStart = screenType == LanguagesScreenType.FIRST_LAUNCH
        launch(Dispatchers.IO) {
            if (isFirstStart) {
                mixpanelAnalytics.FIRST_LAUNCH_LANGUAGE_SELECTED(item.value)
            } else {
                internalAnalyticsV2.languageChange(item.value)
            }
            internalAnalytics.eventLanguage(item.value)
        }
        launch(Dispatchers.IO) {
            savingInProgress.set(true)
            if (screenType == LanguagesScreenType.NATIVE_LANGUAGE) {
                if (item.id == -1) {
                    localStorage.secondLanguage = ""
                    localStorage.secondLanguageName = ""
                    languagesNetworking.deleteSecondLanguage()
                } else {
                    localStorage.secondLanguage = item.value
                    localStorage.secondLanguageName = item.label
                    languagesNetworking.saveSecondLanguage(item.id)
                }
                withContext(Dispatchers.Main) {
                    presenter.presentActivityResult()
                    presenter.close()
                }
            } else {
                localStorage.currentLanguage = item.value
                localStorage.currentLanguageName = item.label
                languagesNetworking.saveLanguage(item.id, isFirstStart)
                withContext(Dispatchers.Main) {
                    presenter.presentMainActivity(isFirstStart)
                }
            }
        }
    }

    override fun requestClose() {
        presenter.close()
    }

    private companion object {
        /** English in the server's language list (GET /api/v1/languages). */
        const val ENGLISH_ID = 97
    }
}
