package com.lolaspeak.lolaspeak.modules.appiconselector.interactor

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput

class AppIconSelectorInteractor(
    private val presenter: AppIconSelectorPresenterInput,
    private val localStorage: LocalStorageInput,
    private val lastAvailableIconNumber: Int,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : AppIconSelectorInteractorInput {

    private var selectedIconId: Int = localStorage.currentIconId

    override fun initialize() {
        if (lastAvailableIconNumber == -1) {
            close()
            return
        }
        val models = getAppIconItems()
        presenter.presentIcons(models)
    }

    private fun getAppIconItems(): List<AppIconItem> {
        return AppIconSelectorHelper.getAvailableIcons(lastAvailableIconNumber).map { appIcon ->
            AppIconItem(appIcon, appIcon.id == selectedIconId)
        }
    }

    override fun applySelectedIcon() {
        if (selectedIconId != localStorage.currentIconId) {
            localStorage.currentIconId = selectedIconId
            mixpanelAnalytics.SETTINGS_CHANGED_ICON(selectedIconId)
            presenter.presentIconChange(selectedIconId)
            return
        }
        close()
    }

    override fun setSelectedIconId(iconId: Int) {
        selectedIconId = iconId
        val models = getAppIconItems()
        presenter.presentIcons(models)
    }

    override fun close() {
        presenter.close()
    }
}
