package com.lolaspeak.lolaspeak.modules.main.router

import android.content.Intent
import android.content.pm.PackageManager
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity
import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.modules.main.components.GiftForYouModal
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class MainRouter : MainRouterInput {
    private var xi: ,
    fun MainRouter(activity: WeakReference<MainActivity>): public {
        activity = activity
    }
    fun openLanguageActivity(): Unit {
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        mainActivity.finishAffinity()
        val intent: Intent = Intent(mainActivity, (Class<?>) LanguagesActivity.class)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
        mainActivity.startActivity(intent)
        mainActivity.overridePendingTransition(0, 0)
    }
    fun openGetStartedActivity(): Unit {
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        mainActivity.finishAffinity()
        mainActivity.startActivity(Intent(mainActivity, (Class<?>) GetStartedActivity.class))
        mainActivity.overridePendingTransition(0, 0)
    }
    fun openOnboardingActivity(): Unit {
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        mainActivity.startActivity(Intent(mainActivity, (Class<?>) OnboardingActivity.class))
        mainActivity.overridePendingTransition(0, 0)
    }
    fun openFirstLaunchActivity(): Unit {
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        mainActivity.startActivity(Intent(mainActivity, (Class<?>) FirstLaunchActivity.class))
        mainActivity.overridePendingTransition(0, 0)
    }
    fun openPaywall(source: Source): Unit {
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        val intent: Intent = Intent(mainActivity, (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source)
        mainActivity.startActivity(intent)
    }
    fun openWinbackOffer(source: Source, isFirstOffer: Boolean): Unit {
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        val intent: Intent = Intent(mainActivity, (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, isFirstOffer)
        mainActivity.startActivity(intent)
    }
    fun openGiftForYouModal(source: Source): Unit {
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        GiftForYouModal.INSTANCE.newInstance(source).show(mainActivity.getSupportFragmentManager(), GiftForYouModal.TAG)
    }
    fun openProfileStreak(): Unit {
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        val intent: Intent = Intent(mainActivity, (Class<?>) ProfileActivity.class)
        intent.putExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, true)
        mainActivity.startActivity(intent)
    }
    fun restartMainActivity(): Unit {
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        mainActivity.finishAffinity()
        try {
        val packageManager: PackageManager = mainActivity.getPackageManager()
        val launchIntentForPackage: Intent = packageManager != null ? packageManager.getLaunchIntentForPackage(mainActivity.getPackageName()) : null
        if (launchIntentForPackage != null) {
        mainActivity.startActivity(launchIntentForPackage)
        } catch (Exception unused) {
    }
    fun openGiftPurchaseScreen(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) GiftPurchaseActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.GIFT_BADGE)
        val mainActivity: MainActivity = activity.get()
        if (mainActivity != null) {
        mainActivity.startActivity(intent)
    }
}
