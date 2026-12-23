package com.lolaspeak.lolaspeak.modules.main.activity

import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface MainActivityInput {
    fun displayNavigationState(state: TabItemState)
    fun displayAuthorizedWithLink(email: String)
    fun displayFirstLaunchLanguage()
    fun displayGetStartedActivity()
    fun displayShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int)
    fun displayOnboardingActivity()
    fun displayFirstLaunchActivity()
    fun showLoader()
    fun hideLoader()
    fun displayPaywall(source: Source)
    fun displayWinbackOffer(source: Source, isFirstOffer: Boolean)
    fun showMinimalVersionAlert()
    fun showNewestVersionAlert()
    fun openGooglePlayUpdatePage()
    fun displayTabs()
    fun displayLoaderTitle(title: String, showProgress: Boolean)
    fun displayLoaderMessage(message: String)
    fun hidePaywallBadge()
    fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    )
    fun hideGiftBadge()
    fun showGiftBadge(image: String, text: String)
    fun paywallRequestedFromChildFragment(source: Source)
    fun displayGiftForYouModal(source: Source)
    fun giftPurchaseRequestedFromChildFragment()
    fun firstLoadStarted()
    fun firstLoadCompleted()
    fun displayProfileStreak()
    fun displayMainActivityRestart()
    fun displayWordsToLearn()
    fun displayDailyWidgetUpdate()
    fun displaySuccessScreen(successVideoUrl: String)
}
