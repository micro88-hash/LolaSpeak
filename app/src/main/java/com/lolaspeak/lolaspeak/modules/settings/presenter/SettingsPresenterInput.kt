package com.lolaspeak.lolaspeak.modules.settings.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime

interface SettingsPresenterInput {
    fun presentRecordingSwitch(enabled: Boolean)
    fun presentButtonLoader(loading: Boolean)
    fun presentSuccessEmailSent(email: String)
    fun presentAuthorizedUser(userEmail: String)
    fun presentLoaderState(showLoader: Boolean)
    fun presentMainActivity(fromLogout: Boolean)
    fun presentEnglishLevelActivity(currentEnglishLevel: EnglishLevel)
    fun presentLanguagesScreen(screenType: LanguagesScreenType)
    fun presentChangeLanguageScreen()
    fun presentJourneySettingsActivity()
    fun presentMenu(
        menuType: SettingsMenuType,
        isAuthorized: Boolean,
        email: String?,
        notificationIsEnabled: Boolean,
        dailyNotificationTime: DailyNotificationTime,
        versionName: String,
        versionCode: Int,
        userID: String,
        isSubscribed: Boolean,
        hasGiftPurchases: Boolean,
        newJourneyFlow: Boolean,
        hasFamilyPlan: Boolean
    )
    fun requestNotification()
    fun disableNotification()
    fun presentSharePopup()
    fun close()
    fun presentIssueReportModal()
    fun presentCancelSubscription()
    fun presentFaqList()
    fun presentDailyWordsWidgetModal()
    fun presentGiftPurchaseScreen()
    fun presentGiftPurchaseList()
    fun presentGiftActivationScreen()
    fun presentFamilyPlanListScreen()
    fun presentPaywall()
    fun presentWinbackOffer()
}
