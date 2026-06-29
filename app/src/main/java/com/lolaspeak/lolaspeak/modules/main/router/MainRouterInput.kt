package com.lolaspeak.lolaspeak.modules.main.router

import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface MainRouterInput {

    fun openFirstLaunchActivity(): Unit
    fun openGetStartedActivity(): Unit
    fun openGiftForYouModal(source: Source): Unit
    fun openGiftPurchaseScreen(): Unit
    fun openLanguageActivity(): Unit
    fun openOnboardingActivity(): Unit
    fun openPaywall(source: Source): Unit
    fun openProfileStreak(): Unit
    fun openWinbackOffer(source: Source, isFirstOffer: Boolean): Unit
    fun restartMainActivity(): Unit
}
