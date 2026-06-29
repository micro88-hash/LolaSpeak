package com.lolaspeak.lolaspeak.modules.settings.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
import java.util.List
interface SettingsActivityInput {

    fun close(): Unit
    fun disableNotification(): Unit
    fun displayAuthorizedUser(userEmail: String): Unit
    fun displayButtonLoader(loading: Boolean): Unit
    fun displayCancelSubscription(): Unit
    fun displayChangeLanguageScreen(): Unit
    fun displayDailyWordsWidgetModal(): Unit
    fun displayEnglishLevelActivity(currentEnglishLevel: EnglishLevel): Unit
    fun displayFamilyPlanListScreen(): Unit
    fun displayFaqList(): Unit
    fun displayGiftActivationScreen(): Unit
    fun displayGiftPurchaseList(): Unit
    fun displayGiftPurchaseScreen(): Unit
    fun displayIssueReportModal(): Unit
    fun displayJourneySettingsActivity(): Unit
    fun displayLanguagesScreen(screenType: LanguagesScreenType): Unit
    fun displayLoaderState(showLoader: Boolean): Unit
    fun displayMainActivity(fromLogout: Boolean): Unit
    fun displayMenu(data: List<SettingsItem>): Unit
    fun displayPaywall(): Unit
    fun displayRecordingSwitch(enabled: Boolean): Unit
    fun displaySharePopup(): Unit
    fun displaySuccessEmailSent(email: String): Unit
    fun displayWinbackOffer(): Unit
    fun requestNotification(): Unit
}
