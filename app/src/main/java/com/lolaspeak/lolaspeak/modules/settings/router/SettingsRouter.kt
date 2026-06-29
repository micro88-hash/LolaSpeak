package com.lolaspeak.lolaspeak.modules.settings.router

import android.content.Intent
import android.content.pm.PackageManager
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity
import com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class SettingsRouter : SettingsRouterInput {
    private var xi: ,
    fun SettingsRouter(activity: WeakReference<SettingsActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        settingsActivity.finish()
    }
    fun openIssueReportModal(): Unit {
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.SETTINGS, null, null, null, null, null, null, null, 4078, null).show(settingsActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openSettings(launcher: ActivityResultLauncher<Intent>): Unit {
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        val putExtra: Intent = Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", settingsActivity.getPackageName())
        Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)")
        launcher.launch(putExtra)
    }
    fun openFaqList(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) FaqListActivity.class)
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        settingsActivity.startActivity(intent)
    }
    fun openDailyWordsWidgetModal(): Unit {
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        DailyWordsWidgetModal.INSTANCE.newInstance(true).show(settingsActivity.getSupportFragmentManager(), DailyWordsWidgetModal.TAG)
    }
    fun openGiftPurchaseScreen(launcher: ActivityResultLauncher<Intent>): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) GiftPurchaseActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SETTINGS)
        launcher.launch(intent)
    }
    fun openGiftPurchaseList(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) GiftPurchaseListActivity.class)
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        settingsActivity.startActivity(intent)
    }
    fun openGiftActivationScreen(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) GiftActivationActivity.class)
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        settingsActivity.startActivity(intent)
    }
    fun openFamilyPlanListScreen(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) FamilyPlanListActivity.class)
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        settingsActivity.startActivity(intent)
    }
    fun openPaywall(launcher: ActivityResultLauncher<Intent>): Unit {
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        val intent: Intent = Intent(settingsActivity, (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SETTINGS)
        launcher.launch(intent)
    }
    fun openWinbackOffer(launcher: ActivityResultLauncher<Intent>): Unit {
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        val intent: Intent = Intent(settingsActivity, (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SETTINGS)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        launcher.launch(intent)
    }
    fun openEnglishLevelActivity(launcher: ActivityResultLauncher<Intent>, currentEnglishLevel: EnglishLevel): Unit {
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        val intent: Intent = Intent(settingsActivity, (Class<?>) EnglishLevelActivity.class)
        intent.putExtra(EnglishLevelActivity.CURRENT_ENGLISH_LEVEL_EXTRA, currentEnglishLevel)
        launcher.launch(intent)
    }
    fun openLanguagesScreen(screenType: LanguagesScreenType): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) LanguagesActivity.class)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, screenType)
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        settingsActivity.startActivity(intent)
    }
    fun openChangeLanguageScreen(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) ChangeLanguageActivity.class)
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        settingsActivity.startActivity(intent)
    }
    fun openJourneySettingsActivity(launcher: ActivityResultLauncher<Intent>): Unit {
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        val intent: Intent = Intent(settingsActivity, (Class<?>) JourneySettingsActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SETTINGS)
        launcher.launch(intent)
    }
    fun openCancelSubscriptionActivity(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) CancelSubscriptionActivity.class)
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        settingsActivity.startActivity(intent)
    }
    fun openMainActivity(fromLogout: Boolean): Unit {
        val settingsActivity: SettingsActivity = activity.get()
        if (settingsActivity != null) {
        settingsActivity.finishAffinity()
        try {
        val packageManager: PackageManager = settingsActivity.getPackageManager()
        val launchIntentForPackage: Intent = packageManager != null ? packageManager.getLaunchIntentForPackage(settingsActivity.getPackageName()) : null
        if (launchIntentForPackage != null) {
        launchIntentForPackage.putExtra(MainActivity.OPENED_FROM_LOGOUT_EXTRA, fromLogout)
        settingsActivity.startActivity(launchIntentForPackage)
        } catch (Exception unused) {
    }
}
