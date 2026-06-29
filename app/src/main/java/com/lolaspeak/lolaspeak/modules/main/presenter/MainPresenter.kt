package com.lolaspeak.lolaspeak.modules.main.presenter

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class MainPresenter : MainPresenterInput {
    private var k: ,
    fun MainPresenter(activity: WeakReference<MainActivityInput>): public {
        activity = activity
    }
    fun presentNavigationState(state: TabItemState): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayNavigationState(state)
    }
    fun presentAuthorizedWithLink(email: String): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayAuthorizedWithLink(email)
    }
    fun presentLanguageActivity(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayLanguageActivity()
    }
    fun presentGetStartedActivity(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayGetStartedActivity()
    }
    fun presentOnboardingActivity(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayOnboardingActivity()
    }
    fun presentFirstLaunchActivity(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayFirstLaunchActivity()
    }
    fun showLoader(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.showLoader()
    }
    fun hideLoader(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.hideLoader()
    }
    fun presentPaywall(source: Source): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayPaywall(source)
    }
    fun presentWinbackOffer(source: Source, isFirstOffer: Boolean): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayWinbackOffer(source, isFirstOffer)
    }
    fun presentMinimalVersionAlert(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.showMinimalVersionAlert()
    }
    fun presentNewestVersionAlert(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.showNewestVersionAlert()
    }
    fun presentUpdate(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.openGooglePlayUpdatePage()
    }
    fun presentTabs(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayTabs()
    }
    fun presentLoaderTitle(title: String, showProgress: Boolean): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayLoaderTitle(title, showProgress)
    }
    fun presentLoaderMessage(message: String): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayLoaderMessage(message)
    }
    fun hidePaywallBadge(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.hidePaywallBadge()
    }
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.showPaywallBadge(currentPaywallType, trialAvailable, expirationMillis, discount)
    }
    fun hideGiftBadge(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.hideGiftBadge()
    }
    fun showGiftBadge(image: String, text: String): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.showGiftBadge(image, text)
    }
    fun presentGiftForYouModal(source: Source): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayGiftForYouModal(source)
    }
    fun presentProfileStreak(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayProfileStreak()
    }
    fun presentMainActivityRestart(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayMainActivityRestart()
    }
    fun presentWordsToLearn(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayWordsToLearn()
    }
    fun presentDailyWidgetUpdate(): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displayDailyWidgetUpdate()
    }
    fun presentSuccessScreen(successVideoUrl: String): Unit {
        val mainActivityInput: MainActivityInput = activity.get()
        if (mainActivityInput != null) {
        mainActivityInput.displaySuccessScreen(successVideoUrl)
    }
}
