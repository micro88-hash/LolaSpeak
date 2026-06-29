package com.lolaspeak.lolaspeak.modules.settings.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
interface SettingsInteractorInput {

    fun cancelSubscription(): Unit
    fun close(): Unit
    fun deleteAccount(): Unit
    fun initialize(notificationsPermissionGranted: Boolean): Unit
    fun notificationPermissionCompleted(granted: Boolean): Unit
    fun requestAuthorization(email: String, packageName: String): Unit
    fun requestChangeLanguageDialog(): Unit
    fun requestDailyWordsWidgetModal(): Unit
    fun requestEnglishLevelActivity(): Unit
    fun requestFamilyPlanListScreen(): Unit
    fun requestFamilyPlanPaywall(): Unit
    fun requestFaqList(): Unit
    fun requestGiftActivationScreen(): Unit
    fun requestGiftPurchaseList(): Unit
    fun requestGiftPurchaseScreen(): Unit
    fun requestIssueReportModal(): Unit
    fun requestJourneySettingsActivity(): Unit
    fun requestLogout(): Unit
    fun requestNotificationStateChanged(isEnabled: Boolean): Unit
    fun requestNotificationTimeChanged(time: DailyNotificationTime): Unit
    fun requestSharePopup(): Unit
    fun setSelectedEnglishLevel(selectedEnglishLevel: EnglishLevel): Unit
    fun trackDailyWordsWidgetModalResult(result: Boolean): Unit
    fun updateGiftPurchases(): Unit
    fun updateSubscriptionData(): Unit
}
