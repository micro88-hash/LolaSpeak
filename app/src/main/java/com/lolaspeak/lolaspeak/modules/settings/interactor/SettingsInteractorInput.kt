package com.lolaspeak.lolaspeak.modules.settings.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime

interface SettingsInteractorInput {
    fun initialize(notificationsPermissionGranted: Boolean)
    fun requestAuthorization(email: String, packageName: String)
    fun requestEnglishLevelActivity()
    fun requestJourneySettingsActivity()
    fun setSelectedEnglishLevel(selectedEnglishLevel: EnglishLevel)
    fun requestChangeLanguageDialog()
    fun requestLogout()
    fun requestNotificationStateChanged(isEnabled: Boolean)
    fun requestNotificationTimeChanged(time: DailyNotificationTime)
    fun notificationPermissionCompleted(granted: Boolean)
    fun requestSharePopup()
    fun close()
    fun requestIssueReportModal()
    fun deleteAccount()
    fun cancelSubscription()
    fun requestFaqList()
    fun requestDailyWordsWidgetModal()
    fun trackDailyWordsWidgetModalResult(result: Boolean)
    fun requestGiftPurchaseScreen()
    fun requestGiftPurchaseList()
    fun requestGiftActivationScreen()
    fun updateGiftPurchases()
    fun requestFamilyPlanListScreen()
    fun requestFamilyPlanPaywall()
    fun updateSubscriptionData()
}
