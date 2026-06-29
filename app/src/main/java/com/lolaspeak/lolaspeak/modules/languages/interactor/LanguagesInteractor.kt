package com.lolaspeak.lolaspeak.modules.languages.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
import com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.ArrayList
import java.util.Collection
import java.util.List
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class LanguagesInteractor : LanguagesInteractorInput, CoroutineScope {
    private var k: ,
    private var currentLanguageItem: FirstLaunchListItem
    private val internalAnalytics: InternalAnalyticsInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private var languageList: List<FirstLaunchListItem>
    private val languagesNetworking: LanguagesNetworkingInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: LanguagesPresenterInput
    private val savingInProgress: AtomicBoolean
    private val screenType: LanguagesScreenType
    private val showSkip: Boolean
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun LanguagesInteractor(presenter: LanguagesPresenterInput, languagesNetworking: LanguagesNetworkingInput, internalAnalytics: InternalAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput, screenType: LanguagesScreenType, z: Boolean): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        languagesNetworking = languagesNetworking
        internalAnalytics = internalAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        screenType = screenType
        showSkip = z
        languageList = ArrayList()
        savingInProgress = AtomicBoolean(false)
    }
    fun initialize(userLanguages: List<String>): Unit {
        prepareInitialData(userLanguages)
    }
    fun prepareInitialData(userLanguages: List<String>): Unit {
        presenter.presentSkipButtonState(showSkip)
        presenter.presentHeadersAndList(screenType)
        launch(this, Dispatchers.getIO(), null, LanguagesInteractor$prepareInitialData$1(this, userLanguages, null), 2, null)
    }
    fun chooseLanguage(item: FirstLaunchListItem): Unit {
        currentLanguageItem = item
        val list: List<FirstLaunchListItem> = languageList
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        for (FirstLaunchListItem firstLaunchListItem : list) {
        arrayList.add(FirstLaunchListItem.copy$default(firstLaunchListItem, 0, null, null, 0, Intrinsics.areEqual(firstLaunchListItem.getValue(), item.getValue()), null, 0, false, false, false, 1007, null))
        languageList = toMutableList((Collection) arrayList)
        presenter.presentContinueButtonEnabledState(currentLanguageItem != null)
        presenter.presentLanguages(languageList)
    }
    fun requestApply(): Unit {
        FirstLaunchListItem firstLaunchListItem
        if (savingInProgress.get() || (firstLaunchListItem = currentLanguageItem) == null) {
        return
        val z: Boolean = screenType == LanguagesScreenType.FIRST_LAUNCH
        val languagesInteractor: LanguagesInteractor = this
        launch(languagesInteractor, Dispatchers.getIO(), null, LanguagesInteractor$requestApply$1(z, this, firstLaunchListItem, null), 2, null)
        launch(languagesInteractor, Dispatchers.getIO(), null, LanguagesInteractor$requestApply$2(this, firstLaunchListItem, z, null), 2, null)
    }
    fun requestClose(): Unit {
        presenter.close()
    }
}
