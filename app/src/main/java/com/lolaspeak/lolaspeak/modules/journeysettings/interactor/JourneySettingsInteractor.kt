package com.lolaspeak.lolaspeak.modules.journeysettings.interactor

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworkingInput
import com.lolaspeak.lolaspeak.modules.journeysettings.presenter.JourneySettingsPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.ArrayList
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class JourneySettingsInteractor : JourneySettingsInteractorInput, CoroutineScope {
    private var xi: ,
    private var allItemTypes: JourneyItemType>
    private var disabledItemTypes: List<JourneyItemType>
    private val internalAnalyticsV2: InternalAnalyticsV2
    private var minAvailableItemTypes: Int
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: JourneySettingsNetworkingInput
    private val presenter: JourneySettingsPresenterInput
    private val source: Source
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun JourneySettingsInteractor(presenter: JourneySettingsPresenterInput, networking: JourneySettingsNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2, source: Source): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        source = source
        allItemTypes = emptyList()
        disabledItemTypes = ArrayList()
    }
    fun getJourneySettingsItems(): List<JourneySettingsItem> {
        List<? extends JourneyItemType> list = allItemTypes
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        for (JourneyItemType journeyItemType : list) {
        arrayList.add(JourneySettingsItem(journeyItemType, disabledItemTypes.contains(journeyItemType)))
        return arrayList
    }
    fun initialize(): Unit {
        launch(this, Dispatchers.getIO(), null, JourneySettingsInteractor$initialize$1(this, null), 2, null)
    }
    fun close(withAnalyticsEvent: Boolean): Unit {
        if (withAnalyticsEvent) {
        mixpanelAnalytics.JOURNEY_SETTINGS_CLOSE_FULL_SCREEN()
        presenter.close()
    }
    fun saveJourneyItemTypes(): Unit {
        launch(this, Dispatchers.getIO(), null, JourneySettingsInteractor$saveJourneyItemTypes$1(this, null), 2, null)
    }
    fun onItemChanged(item: JourneySettingsItem, disabled: Boolean): Unit {
        if (disabled) {
        if (!disabledItemTypes.contains(item.getItemType())) {
        disabledItemTypes.add(item.getItemType())
        } else {
        disabledItemTypes.remove(item.getItemType())
        presenter.presentJourneySettingsItemList(getJourneySettingsItems())
        val size: Int = allItemTypes.size() - disabledItemTypes.size()
        val i: Int = minAvailableItemTypes
        if (size < i) {
        presenter.presentMinAvailableItemTypesAlert(i)
    }
    fun onMinAvailableItemTypesAlertClosed(): Unit {
        removeLastOrNull(disabledItemTypes)
        presenter.presentJourneySettingsItemList(getJourneySettingsItems())
    }
}
