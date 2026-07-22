package com.lolaspeak.lolaspeak.modules.journeysettings.presenter

import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem

interface JourneySettingsPresenterInput {

    fun close(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentJourneySettingsItemList(items: List<JourneySettingsItem>): Unit
    fun presentMinTypeCountHint(minAvailableItemTypes: Int): Unit
    fun presentMinAvailableItemTypesAlert(minAvailableItemTypes: Int): Unit
    fun presentActivityResult(): Unit
}
