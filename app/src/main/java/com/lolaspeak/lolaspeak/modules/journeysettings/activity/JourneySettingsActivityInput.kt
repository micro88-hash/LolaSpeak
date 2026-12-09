package com.lolaspeak.lolaspeak.modules.journeysettings.activity

import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem

interface JourneySettingsActivityInput {

    fun close(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayJourneySettingsItemList(items: List<JourneySettingsItem>): Unit
    fun displayMinTypeCountHint(minAvailableItemTypes: Int): Unit
    fun displayMinAvailableItemTypesAlert(minAvailableItemTypes: Int): Unit
    fun displayActivityResult(): Unit
}
