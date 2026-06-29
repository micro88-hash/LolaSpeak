package com.lolaspeak.lolaspeak.modules.journeysettings.presenter

import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivityInput
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import java.lang.ref.WeakReference
import java.util.List
class JourneySettingsPresenter : JourneySettingsPresenterInput {
    private var xi: ,
    fun JourneySettingsPresenter(activity: WeakReference<JourneySettingsActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val journeySettingsActivityInput: JourneySettingsActivityInput = activity.get()
        if (journeySettingsActivityInput != null) {
        journeySettingsActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val journeySettingsActivityInput: JourneySettingsActivityInput = activity.get()
        if (journeySettingsActivityInput != null) {
        journeySettingsActivityInput.displayLoaderState(visible)
    }
    fun presentJourneySettingsItemList(items: List<JourneySettingsItem>): Unit {
        val journeySettingsActivityInput: JourneySettingsActivityInput = activity.get()
        if (journeySettingsActivityInput != null) {
        journeySettingsActivityInput.displayJourneySettingsItemList(items)
    }
    fun presentMinTypeCountHint(minAvailableItemTypes: Int): Unit {
        val journeySettingsActivityInput: JourneySettingsActivityInput = activity.get()
        if (journeySettingsActivityInput != null) {
        journeySettingsActivityInput.displayMinTypeCountHint(minAvailableItemTypes)
    }
    fun presentMinAvailableItemTypesAlert(minAvailableItemTypes: Int): Unit {
        val journeySettingsActivityInput: JourneySettingsActivityInput = activity.get()
        if (journeySettingsActivityInput != null) {
        journeySettingsActivityInput.displayMinAvailableItemTypesAlert(minAvailableItemTypes)
    }
    fun presentActivityResult(): Unit {
        val journeySettingsActivityInput: JourneySettingsActivityInput = activity.get()
        if (journeySettingsActivityInput != null) {
        journeySettingsActivityInput.displayActivityResult()
    }
}
