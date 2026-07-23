package com.lolaspeak.lolaspeak.modules.settings.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem

interface SettingsActivityInput {
    fun displayRecordingSwitch(enabled: Boolean)
    fun displayButtonLoader(loading: Boolean)
    fun displaySuccessEmailSent(email: String)
    fun displayAuthorizedUser(userEmail: String)
    fun displayLoaderState(showLoader: Boolean)
    fun displayMainActivity(fromLogout: Boolean)
    fun displayEnglishLevelActivity(currentEnglishLevel: EnglishLevel)
    fun displayLanguagesScreen(screenType: LanguagesScreenType)
    fun displayChangeLanguageScreen()
    fun displayJourneySettingsActivity()
    fun displayMenu(data: List<SettingsItem>)
    fun requestNotification()
    fun disableNotification()
    fun displaySharePopup()
    fun close()
    fun displayIssueReportModal()
    fun displayCancelSubscription()
    fun displayFaqList()
    fun displayDailyWordsWidgetModal()
    fun displayGiftPurchaseScreen()
    fun displayGiftPurchaseList()
    fun displayGiftActivationScreen()
    fun displayFamilyPlanListScreen()
    fun displayPaywall()
    fun displayWinbackOffer()
}
