package com.lolaspeak.lolaspeak.modules.main.presenter

import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface MainPresenterInput {
    fun presentNavigationState(state: TabItemState)
    fun presentAuthorizedWithLink(email: String)
    fun presentFirstLaunchLanguage()
    fun presentGetStartedActivity()
    fun presentShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int)
    fun presentOnboardingActivity()
    fun presentFirstLaunchActivity()
    fun showLoader()
    fun hideLoader()
    fun presentPaywall(source: Source)
    fun presentWinbackOffer(source: Source, isFirstOffer: Boolean)
    fun presentMinimalVersionAlert()
    fun presentNewestVersionAlert()
    fun presentUpdate()
    fun presentTabs()
    fun presentLoaderTitle(title: String, showProgress: Boolean)
    fun presentLoaderMessage(message: String)
    fun hidePaywallBadge()
    fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    )
    fun hideGiftBadge()
    fun showGiftBadge(image: String, text: String)
    fun presentGiftForYouModal(source: Source)
    fun presentProfileStreak()
    fun presentMainActivityRestart()
    fun presentWordsToLearn()
    fun presentDailyWidgetUpdate()
    fun presentSuccessScreen(successVideoUrl: String)
}
