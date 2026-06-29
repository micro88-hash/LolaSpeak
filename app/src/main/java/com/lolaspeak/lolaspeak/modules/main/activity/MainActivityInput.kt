package com.lolaspeak.lolaspeak.modules.main.activity

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface MainActivityInput {

    fun displayAuthorizedWithLink(email: String): Unit
    fun displayDailyWidgetUpdate(): Unit
    fun displayFirstLaunchActivity(): Unit
    fun displayGetStartedActivity(): Unit
    fun displayGiftForYouModal(source: Source): Unit
    fun displayLanguageActivity(): Unit
    fun displayLoaderMessage(message: String): Unit
    fun displayLoaderTitle(title: String, showProgress: Boolean): Unit
    fun displayMainActivityRestart(): Unit
    fun displayNavigationState(state: TabItemState): Unit
    fun displayOnboardingActivity(): Unit
    fun displayPaywall(source: Source): Unit
    fun displayProfileStreak(): Unit
    fun displaySuccessScreen(successVideoUrl: String): Unit
    fun displayTabs(): Unit
    fun displayWinbackOffer(source: Source, isFirstOffer: Boolean): Unit
    fun displayWordsToLearn(): Unit
    fun firstLoadCompleted(): Unit
    fun firstLoadStarted(): Unit
    fun giftPurchaseRequestedFromChildFragment(): Unit
    fun hideGiftBadge(): Unit
    fun hideLoader(): Unit
    fun hidePaywallBadge(): Unit
    fun openGooglePlayUpdatePage(): Unit
    fun paywallRequestedFromChildFragment(source: Source): Unit
    fun showGiftBadge(image: String, text: String): Unit
    fun showLoader(): Unit
    fun showMinimalVersionAlert(): Unit
    fun showNewestVersionAlert(): Unit
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit
}
