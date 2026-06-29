package com.lolaspeak.lolaspeak.modules.main.presenter

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface MainPresenterInput {

    fun hideGiftBadge(): Unit
    fun hideLoader(): Unit
    fun hidePaywallBadge(): Unit
    fun presentAuthorizedWithLink(email: String): Unit
    fun presentDailyWidgetUpdate(): Unit
    fun presentFirstLaunchActivity(): Unit
    fun presentGetStartedActivity(): Unit
    fun presentGiftForYouModal(source: Source): Unit
    fun presentLanguageActivity(): Unit
    fun presentLoaderMessage(message: String): Unit
    fun presentLoaderTitle(title: String, showProgress: Boolean): Unit
    fun presentMainActivityRestart(): Unit
    fun presentMinimalVersionAlert(): Unit
    fun presentNavigationState(state: TabItemState): Unit
    fun presentNewestVersionAlert(): Unit
    fun presentOnboardingActivity(): Unit
    fun presentPaywall(source: Source): Unit
    fun presentProfileStreak(): Unit
    fun presentSuccessScreen(successVideoUrl: String): Unit
    fun presentTabs(): Unit
    fun presentUpdate(): Unit
    fun presentWinbackOffer(source: Source, isFirstOffer: Boolean): Unit
    fun presentWordsToLearn(): Unit
    fun showGiftBadge(image: String, text: String): Unit
    fun showLoader(): Unit
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit
}
