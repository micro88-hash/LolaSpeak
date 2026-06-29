package com.lolaspeak.lolaspeak.modules.journeysettings.interactor

import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
interface JourneySettingsInteractorInput {

    fun close(withAnalyticsEvent: Boolean): Unit
    fun initialize(): Unit
    fun onItemChanged(item: JourneySettingsItem, disabled: Boolean): Unit
    fun onMinAvailableItemTypesAlertClosed(): Unit
    fun saveJourneyItemTypes(): Unit
}
