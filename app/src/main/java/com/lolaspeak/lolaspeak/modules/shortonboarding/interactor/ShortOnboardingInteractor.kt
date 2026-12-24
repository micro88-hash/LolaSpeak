package com.lolaspeak.lolaspeak.modules.shortonboarding.interactor

import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingHelper
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageType
import com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class ShortOnboardingInteractor(
    private val presenter: ShortOnboardingPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val isSubscribed: Boolean,
    private val freeTrialAvailable: Boolean,
    private val freeTrialDays: Int
) : ShortOnboardingInteractorInput, CoroutineScope by MainScope() {

    private var totalPageCount: Int = 0
    private var currentPageIndex: Int = 0
    private var pages: List<ShortOnboardingPageItem> = emptyList()
    private val abTest19: Boolean = remoteConfigService.getAbTest19()

    override fun initialize() {
        launch(Dispatchers.IO) {
            internalAnalytics.experimentAndroidPaywallMar16(abTest19)
        }
        pages = ShortOnboardingHelper.getScreenScenario().mapNotNull { pageType ->
            if (pageType == ShortOnboardingPageType.FREE_TRIAL_ENABLED) {
                if (freeTrialAvailable) {
                    ShortOnboardingPageItem(pageType, freeTrialDays)
                } else {
                    null
                }
            } else {
                ShortOnboardingPageItem(pageType)
            }
        }
        totalPageCount = pages.size
        presenter.displayPages(pages)
    }

    override fun requestNextPage() {
        currentPageIndex++
        if (currentPageIndex == totalPageCount) {
            if (isSubscribed) {
                presenter.presentFirstLaunchLanguage()
            } else {
                presenter.presentPaywall()
            }
            return
        }
        presenter.presentPage(currentPageIndex)
        if (pages.getOrNull(currentPageIndex)?.type == ShortOnboardingPageType.WHAT_YOU_GET) {
            presenter.presentWhatYouGetPaging(currentPageIndex)
        }
        if (freeTrialAvailable &&
            pages.getOrNull(currentPageIndex)?.type == ShortOnboardingPageType.FREE_TRIAL_ENABLED
        ) {
            presenter.presentFreeTrialEnabled(currentPageIndex)
        }
    }

    override fun requestPrevPage() {
        val skipPrevOnFreeTrial = freeTrialAvailable && currentPageIndex == totalPageCount - 1
        if (currentPageIndex > 0 && !skipPrevOnFreeTrial) {
            currentPageIndex--
            presenter.presentPage(currentPageIndex)
        }
    }
}
