package com.lolaspeak.lolaspeak.modules.journeysettings.interactor

import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem

interface JourneySettingsInteractorInput {

    fun initialize(): Unit
    fun close(withAnalyticsEvent: Boolean): Unit
    fun saveJourneyItemTypes(): Unit
    fun onItemChanged(item: JourneySettingsItem, disabled: Boolean): Unit
    fun onMinAvailableItemTypesAlertClosed(): Unit
}
