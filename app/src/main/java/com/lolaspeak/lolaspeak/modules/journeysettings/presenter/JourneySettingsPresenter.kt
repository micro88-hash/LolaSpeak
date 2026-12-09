package com.lolaspeak.lolaspeak.modules.journeysettings.presenter

import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivityInput
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import java.lang.ref.WeakReference

class JourneySettingsPresenter(
    private val activity: WeakReference<JourneySettingsActivityInput>
) : JourneySettingsPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentJourneySettingsItemList(items: List<JourneySettingsItem>) {
        activity.get()?.displayJourneySettingsItemList(items)
    }

    override fun presentMinTypeCountHint(minAvailableItemTypes: Int) {
        activity.get()?.displayMinTypeCountHint(minAvailableItemTypes)
    }

    override fun presentMinAvailableItemTypesAlert(minAvailableItemTypes: Int) {
        activity.get()?.displayMinAvailableItemTypesAlert(minAvailableItemTypes)
    }

    override fun presentActivityResult() {
        activity.get()?.displayActivityResult()
    }
}
