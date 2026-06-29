package com.lolaspeak.lolaspeak.modules.journeysettings.presenter

import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import java.util.List
interface JourneySettingsPresenterInput {

    fun close(): Unit
    fun presentActivityResult(): Unit
    fun presentJourneySettingsItemList(items: List<JourneySettingsItem>): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentMinAvailableItemTypesAlert(minAvailableItemTypes: Int): Unit
    fun presentMinTypeCountHint(minAvailableItemTypes: Int): Unit
}
