package com.lolaspeak.lolaspeak.modules.journeysettings.interactor

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworkingInput
import com.lolaspeak.lolaspeak.modules.journeysettings.presenter.JourneySettingsPresenterInput
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class JourneySettingsInteractor(
    private val presenter: JourneySettingsPresenterInput,
    private val networking: JourneySettingsNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2,
    private val source: Source
) : JourneySettingsInteractorInput, CoroutineScope by MainScope() {

    private var minAvailableItemTypes: Int = 0
    private var allItemTypes: List<JourneyItemType> = emptyList()
    private var disabledItemTypes: MutableList<JourneyItemType> = ArrayList()

    private val journeySettingsItems: List<JourneySettingsItem>
        get() = allItemTypes.map { itemType ->
            JourneySettingsItem(itemType, disabledItemTypes.contains(itemType))
        }

    override fun initialize() {
        launch(Dispatchers.IO) {
            val response = networking.getJourneyItemTypes()
            if (response != null) {
                mixpanelAnalytics.JOURNEY_SETTINGS_OPEN_FULL_SCREEN(source)
                minAvailableItemTypes = response.minAvailableItemTypes
                allItemTypes = response.data.mapNotNull { data ->
                    JourneyItemType.parseFromSettings(data.itemType)
                }
                disabledItemTypes = response.data
                    .filter { it.disabled }
                    .mapNotNull { data ->
                        JourneyItemType.parseFromSettings(data.itemType)
                    }
                    .toMutableList()
                withContext(Dispatchers.Main) {
                    presenter.presentMinTypeCountHint(minAvailableItemTypes)
                    presenter.presentJourneySettingsItemList(journeySettingsItems)
                    presenter.presentLoaderState(false)
                }
            } else {
                close(false)
            }
        }
    }

    override fun close(withAnalyticsEvent: Boolean) {
        if (withAnalyticsEvent) {
            mixpanelAnalytics.JOURNEY_SETTINGS_CLOSE_FULL_SCREEN()
        }
        presenter.close()
    }

    override fun saveJourneyItemTypes() {
        launch(Dispatchers.IO) {
            val itemTypes = disabledItemTypes.map { it.settingsValue }
            val result = networking.saveJourneyItemTypes(JourneySaveItemTypesRequest(itemTypes))
            if (result != null && result.ok) {
                launch(Dispatchers.IO) {
                    mixpanelAnalytics.JOURNEY_SETTINGS_SAVE_DISABLED_KINDS(itemTypes)
                    internalAnalyticsV2.journeySettingsSaveDisabledKinds(itemTypes)
                }
                withContext(Dispatchers.Main) {
                    presenter.presentActivityResult()
                    close(false)
                }
            }
        }
    }

    override fun onItemChanged(item: JourneySettingsItem, disabled: Boolean) {
        if (disabled) {
            if (!disabledItemTypes.contains(item.itemType)) {
                disabledItemTypes.add(item.itemType)
            }
        } else {
            disabledItemTypes.remove(item.itemType)
        }
        presenter.presentJourneySettingsItemList(journeySettingsItems)
        if (allItemTypes.size - disabledItemTypes.size < minAvailableItemTypes) {
            presenter.presentMinAvailableItemTypesAlert(minAvailableItemTypes)
        }
    }

    override fun onMinAvailableItemTypesAlertClosed() {
        disabledItemTypes.removeLastOrNull()
        presenter.presentJourneySettingsItemList(journeySettingsItems)
    }
}
