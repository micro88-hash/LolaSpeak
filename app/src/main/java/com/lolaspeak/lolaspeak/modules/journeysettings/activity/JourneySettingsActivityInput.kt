package com.lolaspeak.lolaspeak.modules.journeysettings.activity

import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import java.util.List
interface JourneySettingsActivityInput {

    fun close(): Unit
    fun displayActivityResult(): Unit
    fun displayJourneySettingsItemList(items: List<JourneySettingsItem>): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayMinAvailableItemTypesAlert(minAvailableItemTypes: Int): Unit
    fun displayMinTypeCountHint(minAvailableItemTypes: Int): Unit
}
