package com.lolaspeak.lolaspeak.modules.settings.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
interface SettingsRouterInput {

    fun close(): Unit
    fun openCancelSubscriptionActivity(): Unit
    fun openChangeLanguageScreen(): Unit
    fun openDailyWordsWidgetModal(): Unit
    fun openEnglishLevelActivity(launcher: ActivityResultLauncher<Intent>, currentEnglishLevel: EnglishLevel): Unit
    fun openFamilyPlanListScreen(): Unit
    fun openFaqList(): Unit
    fun openGiftActivationScreen(): Unit
    fun openGiftPurchaseList(): Unit
    fun openGiftPurchaseScreen(launcher: ActivityResultLauncher<Intent>): Unit
    fun openIssueReportModal(): Unit
    fun openJourneySettingsActivity(launcher: ActivityResultLauncher<Intent>): Unit
    fun openLanguagesScreen(screenType: LanguagesScreenType): Unit
    fun openMainActivity(fromLogout: Boolean): Unit
    fun openPaywall(launcher: ActivityResultLauncher<Intent>): Unit
    fun openSettings(launcher: ActivityResultLauncher<Intent>): Unit
    fun openWinbackOffer(launcher: ActivityResultLauncher<Intent>): Unit
}
