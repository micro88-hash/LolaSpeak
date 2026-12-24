package com.lolaspeak.lolaspeak.modules.main.presenter

import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class MainPresenter(
    private val activity: WeakReference<MainActivityInput>
) : MainPresenterInput {

    override fun presentNavigationState(state: TabItemState) {
        activity.get()?.displayNavigationState(state)
    }

    override fun presentAuthorizedWithLink(email: String) {
        activity.get()?.displayAuthorizedWithLink(email)
    }

    override fun presentFirstLaunchLanguage() {
        activity.get()?.displayFirstLaunchLanguage()
    }

    override fun presentGetStartedActivity() {
        activity.get()?.displayGetStartedActivity()
    }

    override fun presentShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int) {
        activity.get()?.displayShortOnboardingActivity(isSubscribed, freeTrialAvailable, freeTrialDays)
    }

    override fun presentOnboardingActivity() {
        activity.get()?.displayOnboardingActivity()
    }

    override fun presentFirstLaunchActivity() {
        activity.get()?.displayFirstLaunchActivity()
    }

    override fun showLoader() {
        activity.get()?.showLoader()
    }

    override fun hideLoader() {
        activity.get()?.hideLoader()
    }

    override fun presentPaywall(source: Source) {
        activity.get()?.displayPaywall(source)
    }

    override fun presentWinbackOffer(source: Source, isFirstOffer: Boolean) {
        activity.get()?.displayWinbackOffer(source, isFirstOffer)
    }

    override fun presentMinimalVersionAlert() {
        activity.get()?.showMinimalVersionAlert()
    }

    override fun presentNewestVersionAlert() {
        activity.get()?.showNewestVersionAlert()
    }

    override fun presentUpdate() {
        activity.get()?.openGooglePlayUpdatePage()
    }

    override fun presentTabs() {
        activity.get()?.displayTabs()
    }

    override fun presentLoaderTitle(title: String, showProgress: Boolean) {
        activity.get()?.displayLoaderTitle(title, showProgress)
    }

    override fun presentLoaderMessage(message: String) {
        activity.get()?.displayLoaderMessage(message)
    }

    override fun hidePaywallBadge() {
        activity.get()?.hidePaywallBadge()
    }

    override fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    ) {
        activity.get()?.showPaywallBadge(currentPaywallType, trialAvailable, expirationMillis, discount)
    }

    override fun hideGiftBadge() {
        activity.get()?.hideGiftBadge()
    }

    override fun showGiftBadge(image: String, text: String) {
        activity.get()?.showGiftBadge(image, text)
    }

    override fun presentGiftForYouModal(source: Source) {
        activity.get()?.displayGiftForYouModal(source)
    }

    override fun presentProfileStreak() {
        activity.get()?.displayProfileStreak()
    }

    override fun presentMainActivityRestart() {
        activity.get()?.displayMainActivityRestart()
    }

    override fun presentWordsToLearn() {
        activity.get()?.displayWordsToLearn()
    }

    override fun presentDailyWidgetUpdate() {
        activity.get()?.displayDailyWidgetUpdate()
    }

    override fun presentSuccessScreen(successVideoUrl: String) {
        activity.get()?.displaySuccessScreen(successVideoUrl)
    }
}
