package com.lolaspeak.lolaspeak.modules.settings.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel

interface SettingsRouterInput {
    fun openEnglishLevelActivity(launcher: ActivityResultLauncher<Intent>, currentEnglishLevel: EnglishLevel)
    fun openJourneySettingsActivity(launcher: ActivityResultLauncher<Intent>)
    fun openCancelSubscriptionActivity()
    fun openMainActivity(fromLogout: Boolean)
    fun close()
    fun openIssueReportModal()
    fun openSettings(launcher: ActivityResultLauncher<Intent>)
    fun openFaqList()
    fun openDailyWordsWidgetModal()
    fun openGiftPurchaseScreen(launcher: ActivityResultLauncher<Intent>)
    fun openGiftPurchaseList()
    fun openGiftActivationScreen()
    fun openFamilyPlanListScreen()
    fun openPaywall(launcher: ActivityResultLauncher<Intent>)
    fun openWinbackOffer(launcher: ActivityResultLauncher<Intent>)
}
