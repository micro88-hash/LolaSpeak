package com.lolaspeak.lolaspeak.modules.appiconselector.interactor

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIcon
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.ArrayList
import java.util.List
import kotlin.collections.CollectionsKt
class AppIconSelectorInteractor : AppIconSelectorInteractorInput {
    private var xi: ,
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: AppIconSelectorPresenterInput
    private var selectedIconId: Int
    fun AppIconSelectorInteractor(presenter: AppIconSelectorPresenterInput, localStorage: LocalStorageInput, i: Int, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        presenter = presenter
        localStorage = localStorage
        lastAvailableIconNumber = i
        mixpanelAnalytics = mixpanelAnalytics
        selectedIconId = localStorage.getCurrentIconId()
    }
    fun initialize(): Unit {
        if (lastAvailableIconNumber == -1) {
        close()
        } else {
        presenter.presentIcons(getAppIconItems())
    }
    fun getAppIconItems(): List<AppIconItem> {
        val availableIcons: List<AppIcon> = AppIconSelectorHelper.INSTANCE.getAvailableIcons(lastAvailableIconNumber)
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(availableIcons, 10))
        for (AppIcon appIcon : availableIcons) {
        arrayList.add(AppIconItem(appIcon, appIcon.getId() == selectedIconId))
        return arrayList
    }
    fun applySelectedIcon(): Unit {
        if (selectedIconId != localStorage.getCurrentIconId()) {
        localStorage.setCurrentIconId(selectedIconId)
        mixpanelAnalytics.SETTINGS_CHANGED_ICON(selectedIconId)
        presenter.presentIconChange(selectedIconId)
        return
        close()
    }
    fun setSelectedIconId(iconId: Int): Unit {
        selectedIconId = iconId
        presenter.presentIcons(getAppIconItems())
    }
    fun close(): Unit {
        presenter.close()
    }
}
