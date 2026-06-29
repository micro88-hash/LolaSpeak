package com.lolaspeak.lolaspeak.modules.settings.presenter

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
interface SettingsPresenterInput {

    fun close(): Unit
    fun disableNotification(): Unit
    fun presentAuthorizedUser(userEmail: String): Unit
    fun presentButtonLoader(loading: Boolean): Unit
    fun presentCancelSubscription(): Unit
    fun presentChangeLanguageScreen(): Unit
    fun presentDailyWordsWidgetModal(): Unit
    fun presentEnglishLevelActivity(currentEnglishLevel: EnglishLevel): Unit
    fun presentFamilyPlanListScreen(): Unit
    fun presentFaqList(): Unit
    fun presentGiftActivationScreen(): Unit
    fun presentGiftPurchaseList(): Unit
    fun presentGiftPurchaseScreen(): Unit
    fun presentIssueReportModal(): Unit
    fun presentJourneySettingsActivity(): Unit
    fun presentLanguagesScreen(screenType: LanguagesScreenType): Unit
    fun presentLoaderState(showLoader: Boolean): Unit
    fun presentMainActivity(fromLogout: Boolean): Unit
    fun presentMenu(menuType: SettingsMenuType, isAuthorized: Boolean, email: String, notificationIsEnabled: Boolean, dailyNotificationTime: DailyNotificationTime, versionName: String, versionCode: Int, userID: String, isSubscribed: Boolean, hasGiftPurchases: Boolean, newJourneyFlow: Boolean, hasFamilyPlan: Boolean): Unit
    fun presentPaywall(): Unit
    fun presentRecordingSwitch(enabled: Boolean): Unit
    fun presentSharePopup(): Unit
    fun presentSuccessEmailSent(email: String): Unit
    fun presentWinbackOffer(): Unit
    fun requestNotification(): Unit
}
