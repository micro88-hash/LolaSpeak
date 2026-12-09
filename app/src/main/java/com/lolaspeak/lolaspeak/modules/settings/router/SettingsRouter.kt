package com.lolaspeak.lolaspeak.modules.settings.router

import android.content.Intent
import android.provider.Settings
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

class SettingsRouter(
    private val activity: WeakReference<SettingsActivity>
) : SettingsRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openIssueReportModal() {
        val settingsActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            IssueReportSource.SETTINGS,
            null,
            null,
            null,
            null,
            null,
            null,
            null
        ).show(settingsActivity.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openSettings(launcher: ActivityResultLauncher<Intent>) {
        val settingsActivity = activity.get() ?: return
        val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
        intent.putExtra(Settings.EXTRA_APP_PACKAGE, settingsActivity.packageName)
        launcher.launch(intent)
    }

    override fun openFaqList() {
        val intent = Intent(activity.get(), FaqListActivity::class.java)
        activity.get()?.startActivity(intent)
    }

    override fun openDailyWordsWidgetModal() {
        val settingsActivity = activity.get() ?: return
        DailyWordsWidgetModal.newInstance(true)
            .show(settingsActivity.supportFragmentManager, DailyWordsWidgetModal.TAG)
    }

    override fun openGiftPurchaseScreen(launcher: ActivityResultLauncher<Intent>) {
        val intent = Intent(activity.get(), GiftPurchaseActivity::class.java)
        intent.putExtra(GiftPurchaseActivity.ACTIVITY_SOURCE_EXTRA, Source.SETTINGS)
        launcher.launch(intent)
    }

    override fun openGiftPurchaseList() {
        val intent = Intent(activity.get(), GiftPurchaseListActivity::class.java)
        activity.get()?.startActivity(intent)
    }

    override fun openGiftActivationScreen() {
        val intent = Intent(activity.get(), GiftActivationActivity::class.java)
        activity.get()?.startActivity(intent)
    }

    override fun openFamilyPlanListScreen() {
        val intent = Intent(activity.get(), FamilyPlanListActivity::class.java)
        activity.get()?.startActivity(intent)
    }

    override fun openPaywall(launcher: ActivityResultLauncher<Intent>) {
        val settingsActivity = activity.get() ?: return
        val intent = Intent(settingsActivity, PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.SETTINGS)
        launcher.launch(intent)
    }

    override fun openWinbackOffer(launcher: ActivityResultLauncher<Intent>) {
        val settingsActivity = activity.get() ?: return
        val intent = Intent(settingsActivity, WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, Source.SETTINGS)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        launcher.launch(intent)
    }

    override fun openEnglishLevelActivity(
        launcher: ActivityResultLauncher<Intent>,
        currentEnglishLevel: EnglishLevel
    ) {
        val settingsActivity = activity.get() ?: return
        val intent = Intent(settingsActivity, EnglishLevelActivity::class.java)
        intent.putExtra(EnglishLevelActivity.CURRENT_ENGLISH_LEVEL_EXTRA, currentEnglishLevel)
        launcher.launch(intent)
    }

    override fun openLanguagesScreen(screenType: LanguagesScreenType) {
        val intent = Intent(activity.get(), LanguagesActivity::class.java)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, screenType)
        activity.get()?.startActivity(intent)
    }

    override fun openChangeLanguageScreen() {
        val intent = Intent(activity.get(), ChangeLanguageActivity::class.java)
        activity.get()?.startActivity(intent)
    }

    override fun openJourneySettingsActivity(launcher: ActivityResultLauncher<Intent>) {
        val settingsActivity = activity.get() ?: return
        val intent = Intent(settingsActivity, JourneySettingsActivity::class.java)
        intent.putExtra(JourneySettingsActivity.ACTIVITY_SOURCE_EXTRA, Source.SETTINGS)
        launcher.launch(intent)
    }

    override fun openCancelSubscriptionActivity() {
        val intent = Intent(activity.get(), CancelSubscriptionActivity::class.java)
        activity.get()?.startActivity(intent)
    }

    override fun openMainActivity(fromLogout: Boolean) {
        val settingsActivity = activity.get() ?: return
        settingsActivity.finishAffinity()
        try {
            val launchIntent = settingsActivity.packageManager
                ?.getLaunchIntentForPackage(settingsActivity.packageName)
            if (launchIntent != null) {
                launchIntent.putExtra(MainActivity.OPENED_FROM_LOGOUT_EXTRA, fromLogout)
                settingsActivity.startActivity(launchIntent)
            }
        } catch (_: Exception) {
        }
    }
}
