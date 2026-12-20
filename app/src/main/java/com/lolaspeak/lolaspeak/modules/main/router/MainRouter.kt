package com.lolaspeak.lolaspeak.modules.main.router

import android.content.Intent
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
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class MainRouter(
    private val activity: WeakReference<MainActivity>
) : MainRouterInput {

    override fun openLanguageActivity() {
        val mainActivity = activity.get() ?: return
        mainActivity.finishAffinity()
        val intent = Intent(mainActivity, LanguagesActivity::class.java)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
        mainActivity.startActivity(intent)
        mainActivity.overridePendingTransition(0, 0)
    }

    override fun openGetStartedActivity() {
        val mainActivity = activity.get() ?: return
        mainActivity.finishAffinity()
        mainActivity.startActivity(Intent(mainActivity, GetStartedActivity::class.java))
        mainActivity.overridePendingTransition(0, 0)
    }

    /** The intro screens (then "Test Your English (Quiz)", then the main screen; no paywall offline). */
    override fun openIntroScreens() {
        val mainActivity = activity.get() ?: return
        mainActivity.finishAffinity()
        val intent = Intent(mainActivity, ShortOnboardingActivity::class.java)
        intent.putExtra(ShortOnboardingActivity.IS_SUBSCRIBED_EXTRA, true)
        mainActivity.startActivity(intent)
        mainActivity.overridePendingTransition(0, 0)
    }

    override fun openOnboardingActivity() {
        val mainActivity = activity.get() ?: return
        mainActivity.startActivity(Intent(mainActivity, OnboardingActivity::class.java))
        mainActivity.overridePendingTransition(0, 0)
    }

    override fun openFirstLaunchActivity() {
        val mainActivity = activity.get() ?: return
        mainActivity.startActivity(Intent(mainActivity, FirstLaunchActivity::class.java))
        mainActivity.overridePendingTransition(0, 0)
    }

    override fun openPaywall(source: Source) {
        val mainActivity = activity.get() ?: return
        val intent = Intent(mainActivity, PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, source)
        mainActivity.startActivity(intent)
    }

    override fun openWinbackOffer(source: Source, isFirstOffer: Boolean) {
        val mainActivity = activity.get() ?: return
        val intent = Intent(mainActivity, WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, source)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, isFirstOffer)
        mainActivity.startActivity(intent)
    }

    override fun openGiftForYouModal(source: Source) {
        val mainActivity = activity.get() ?: return
        GiftForYouModal.newInstance(source)
            .show(mainActivity.supportFragmentManager, GiftForYouModal.TAG)
    }

    override fun openProfileStreak() {
        val mainActivity = activity.get() ?: return
        val intent = Intent(mainActivity, ProfileActivity::class.java)
        intent.putExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, true)
        mainActivity.startActivity(intent)
    }

    override fun restartMainActivity() {
        val mainActivity = activity.get() ?: return
        mainActivity.finishAffinity()
        try {
            val launchIntent = mainActivity.packageManager
                ?.getLaunchIntentForPackage(mainActivity.packageName)
            if (launchIntent != null) {
                mainActivity.startActivity(launchIntent)
            }
        } catch (_: Exception) {
        }
    }

    override fun openGiftPurchaseScreen() {
        val intent = Intent(activity.get(), GiftPurchaseActivity::class.java)
        intent.putExtra(GiftPurchaseActivity.ACTIVITY_SOURCE_EXTRA, Source.GIFT_BADGE)
        activity.get()?.startActivity(intent)
    }
}
