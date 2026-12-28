package com.lolaspeak.lolaspeak.modules.main.router

import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface MainRouterInput {
    fun openFirstLaunchLanguage()
    fun openGetStartedActivity()
    fun openShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int)
    fun openOnboardingActivity()
    fun openFirstLaunchActivity()
    fun openPaywall(source: Source)
    fun openWinbackOffer(source: Source, isFirstOffer: Boolean)
    fun openGiftForYouModal(source: Source)
    fun openProfileStreak()
    fun restartMainActivity()
    fun openGiftPurchaseScreen()
}
