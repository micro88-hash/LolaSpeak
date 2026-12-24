package com.lolaspeak.lolaspeak.modules.main.interactor

import android.net.Uri
import android.util.Log
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
import com.lolaspeak.lolaspeak.modules.main.model.OnboardingStartScreen
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.main.networking.MainNetworkingInput
import com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.UpdateStatus
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.LinkedHashSet
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import android.os.SystemClock
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainInteractor(
    private val presenter: MainPresenterInput,
    private val networking: MainNetworkingInput,
    private val languagesNetworking: LanguagesNetworkingInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val paywallService: PaywallServiceInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val localStorage: LocalStorageInput,
    private val emailAuthLink: Uri?,
    private var openedFromOnboardingLanguages: Boolean,
    private val openedFromLogout: Boolean,
    private var openJourneyTab: Boolean,
    private var openWordsToLearn: Boolean
) : MainInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var loaderMessageJob: Job? = null
    /** When the "Welcome!" / "Welcome back!" title was shown ([MIN_WELCOME_MS] keeps it readable). */
    private var welcomeShownAt = 0L
    private var initializationComplete = false
    private var lastShownPaywall: MutableSet<PaywallType> = LinkedHashSet()
    private var navigationState: TabItemState = TabItemState.JOURNEY
    private var healthCheckResponse: HealthCheckResponse? = null

    override fun initialize() {
        launch(Dispatchers.IO) {
            if (!user.userHasAuthorized()) {
                withContext(Dispatchers.Main) {
                    presenter.presentLoaderTitle("Welcome!", false)
                    welcomeShownAt = SystemClock.elapsedRealtime()
                    playLoaderMessageAnimation()
                }
                user.authorize()
                changeUserIdForAnalytics()
                healthCheckResponse = networking.healthCheck()
            } else {
                if (openedFromLogout) {
                    withContext(Dispatchers.Main) {
                        presenter.presentLoaderTitle("", true)
                    }
                }
                changeUserIdForAnalytics()
                healthCheckResponse = networking.healthCheck()
                withContext(Dispatchers.Main) {
                    if (healthCheckResponse?.onboardingFinished == true) {
                        presenter.presentLoaderTitle("Welcome back!", false)
                        welcomeShownAt = SystemClock.elapsedRealtime()
                        playLoaderMessageAnimation()
                    } else {
                        presenter.presentLoaderTitle("", true)
                    }
                }
            }
            user.revenueCatLogIn()
            // even when everything is ready at once, the welcome title stays on screen long enough to be read
            if (welcomeShownAt != 0L) {
                val remaining = MIN_WELCOME_MS - (SystemClock.elapsedRealtime() - welcomeShownAt)
                if (remaining > 0) delay(remaining)
            }
            checkSoftAndForceUpdate()
        }
    }

    override fun checkOnboardingOnNewIntent() {
        launch(Dispatchers.IO) {
            healthCheckResponse = networking.healthCheck()
            if (healthCheckResponse?.onboardingFinished == true) {
                return@launch
            }
            withContext(Dispatchers.Main) {
                presenter.showLoader()
                presenter.presentMainActivityRestart()
            }
        }
    }

    private suspend fun checkSoftAndForceUpdate() {
        remoteConfigService.fetch()
        mixpanelAnalytics.setInactiveEvents(remoteConfigService.getInactiveEvents())
        mixpanelAnalytics.setMixpanelEnabled(remoteConfigService.isMixpanelEnabled())
        withContext(Dispatchers.Main) {
            val updateStatus = remoteConfigService.getUpdateStatus()
            val currentVersion = UpdateStatus.getAppVersionFromString(BuildConfig.VERSION_NAME)
            when {
                updateStatus.minimalVersion > currentVersion -> {
                    presenter.presentMinimalVersionAlert()
                }
                updateStatus.newestVersion > currentVersion -> {
                    presenter.presentNewestVersionAlert()
                }
                else -> updateStatusChecked()
            }
        }
    }

    override fun requestContinueWithoutUpdate() {
        launch(Dispatchers.IO) {
            updateStatusChecked()
        }
    }

    private suspend fun updateStatusChecked() {
        val link = emailAuthLink
        if (link != null) {
            authorizeByEmailLink(link)
            return
        }
        val onboardingStartScreen = if (localStorage.reviewAccountEmail.isNotEmpty()) {
            OnboardingStartScreen.LANGUAGES
        } else {
            OnboardingStartScreen.GET_STARTED
        }
        checkOnboardingFlow(onboardingStartScreen)
    }

    private suspend fun checkOnboardingFlow(onboardingStartScreen: OnboardingStartScreen) {
        if (openedFromOnboardingLanguages) {
            openedFromOnboardingLanguages = false
            coroutineScope {
                val job1 = launch { networking.prepareUnspeakable() }
                val job2 = launch { paywallService.fetchCurrentPaywallInfo() }
                joinAll(job1, job2)
            }
            paywallService.getCurrentPaywallInfo()?.paywallType?.let { lastShownPaywall.add(it) }
            val paywallInfo = paywallService.getCurrentPaywallInfo()
            val isFamilyMember = paywallInfo?.isSubscribed == true &&
                paywallInfo.subscriptionSource == SubscriptionSource.FAMILY_ATTACHMENT
            withContext(Dispatchers.Main) {
                initializeTabsUI()
                if (isFamilyMember) {
                    presenter.presentOnboardingActivity()
                } else {
                    presenter.presentFirstLaunchActivity()
                }
            }
            return
        }
        // Offline the stored health check always says "onboarding finished", so the intro is tracked on the device:
        // it shows at every launch until the user has gone through all its pages (ShortOnboardingRouter sets
        // introCompleted). The welcome screen (GetStartedActivity: video collage, "Get Started", "I Have an
        // Account") is skipped: the app opens the intro pages directly, with the values it would have passed on.
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled && !localStorage.introCompleted) {
            paywallService.fetchCurrentPaywallInfo()
            val paywall = paywallService.getCurrentPaywallInfo()
            withContext(Dispatchers.Main) {
                stopLoaderAnimation()
                presenter.presentShortOnboardingActivity(
                    paywall?.isSubscribed ?: false,
                    paywall?.annualFreeTrial?.isAvailable ?: false,
                    paywall?.annualFreeTrial?.days ?: 0,
                )
            }
            return
        }
        // Offline the questionnaire (FirstLaunchActivity) is tracked in the DB (user_preferences): it shows at
        // every launch after the intro until it has reached its last page.
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled && !networking.isOnboardingQuestionnaireFinished()) {
            coroutineScope {
                val job1 = launch { networking.prepareUnspeakable() }
                val job2 = launch { paywallService.fetchCurrentPaywallInfo() }
                val job3 = launch { updateSelectedLanguages() }
                joinAll(job1, job2, job3)
            }
            withContext(Dispatchers.Main) {
                initializeTabsUI()
                presenter.presentFirstLaunchActivity()
            }
            return
        }
        if (healthCheckResponse?.onboardingFinished == true) {
            coroutineScope {
                val job1 = launch { networking.prepareUnspeakable() }
                val job2 = launch { paywallService.fetchCurrentPaywallInfo() }
                val job3 = launch { updateSelectedLanguages() }
                joinAll(job1, job2, job3)
            }
            withContext(Dispatchers.Main) {
                initializeTabsUI()
            }
            return
        }
        withContext(Dispatchers.Main) {
            stopLoaderAnimation()
            when (onboardingStartScreen) {
                OnboardingStartScreen.GET_STARTED -> presenter.presentGetStartedActivity()
                OnboardingStartScreen.LANGUAGES -> presenter.presentFirstLaunchLanguage()
            }
        }
    }

    private suspend fun updateSelectedLanguages() {
        val response = languagesNetworking.getSelectedLanguages() ?: return
        response.language?.let { language ->
            localStorage.currentLanguage = language.iso
            localStorage.currentLanguageName = language.name ?: ""
        }
        localStorage.secondLanguage = response.secondLanguage?.iso ?: ""
        localStorage.secondLanguageName = response.secondLanguage?.name ?: ""
    }

    private fun playLoaderMessageAnimation() {
        loaderMessageJob?.cancel()
        loaderMessageJob = launch(Dispatchers.Main) {
            delay(500)
            for (message in loaderMessages) {
                presenter.presentLoaderMessage(message)
                delay(3000)
            }
            presenter.presentLoaderMessage("")
        }
    }

    override fun requestAuthorizeByEmailLink(emailLink: Uri) {
        launch(Dispatchers.IO) {
            authorizeByEmailLink(emailLink)
        }
    }

    private suspend fun authorizeByEmailLink(emailLink: Uri) {
        if (localStorage.emailLinkAuthorization.isNotEmpty()) {
            val token = internalAnalytics.getTokenForUserIdChanging()
            localStorage.tokenForUserIdChanging = token ?: ""
            val authResult = user.authorize(emailLink, localStorage.emailLinkAuthorization)
            if (authResult.success) {
                changeUserIdForAnalytics()
                emailLinkAuthorizationComplete(true)
                internalAnalyticsV2.signIn(localStorage.emailLinkAuthorization)
            } else {
                val message = authResult.error?.message ?: ""
                Log.e("user.authorize", message)
                emailLinkAuthorizationComplete(false)
            }
        } else {
            emailLinkAuthorizationComplete(false)
        }
    }

    private suspend fun changeUserIdForAnalytics() {
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) return
        if (localStorage.tokenForUserIdChanging.isNotEmpty()) {
            internalAnalytics.changeUserId(localStorage.tokenForUserIdChanging)
            localStorage.tokenForUserIdChanging = ""
        }
    }

    override fun hideLoader() {
        presenter.hideLoader()
    }

    private fun initializeTabsUI() {
        presenter.presentTabs()
    }

    private suspend fun emailLinkAuthorizationComplete(success: Boolean) {
        if (success) {
            withContext(Dispatchers.Main) {
                presenter.presentAuthorizedWithLink(localStorage.emailLinkAuthorization)
            }
            if (!user.userHasAuthorized()) {
                user.authorize()
            }
            user.revenueCatLogIn()
            healthCheckResponse = networking.healthCheck()
            val subscriptionData = paywallService.getSubscriptionData()
            val isWebOrFamily =
                subscriptionData.subscriptionSource == SubscriptionSource.FAMILY_ATTACHMENT ||
                    subscriptionData.subscriptionSource == SubscriptionSource.STRIPE
            val webOrFamilyCongratulationShown =
                localStorage.getWebOrFamilyCongratulationShown(user.id)
            if (isWebOrFamily && !webOrFamilyCongratulationShown) {
                localStorage.setWebOrFamilyCongratulationShown(user.id, true)
                val successVideoUrl = remoteConfigService.paywallCongratulationUrl
                withContext(Dispatchers.Main) {
                    stopLoaderAnimation()
                    presenter.presentSuccessScreen(successVideoUrl)
                }
            } else {
                checkOnboardingFlow(OnboardingStartScreen.LANGUAGES)
            }
        } else {
            withContext(Dispatchers.Main) {
                presenter.presentGetStartedActivity()
            }
        }
    }

    override fun successScreenVideoFinished() {
        presenter.presentLoaderTitle("", true)
        launch(Dispatchers.IO) {
            checkOnboardingFlow(OnboardingStartScreen.LANGUAGES)
        }
    }

    private suspend fun checkAndShowPaywall(source: Source) {
        // plans page, winback offer and gift offer are removed
        if (!com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity.PLANS_PAGE_ENABLED) return
        val showWinbackOffer = networking.getShowWinbackOffer()
        if (showWinbackOffer) {
            withContext(Dispatchers.Main) {
                presenter.presentWinbackOffer(source, true)
            }
            return
        }
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType = currentPaywallInfo?.paywallType
        if (paywallType != null &&
            currentPaywallInfo.paywallType != PaywallType.NONE &&
            !currentPaywallInfo.isSubscribed &&
            currentPaywallInfo.paywallType !in lastShownPaywall
        ) {
            if (currentPaywallInfo.paywallType == PaywallType.BEST_OFFER) {
                lastShownPaywall.add(PaywallType.BEST_OFFER)
                lastShownPaywall.add(PaywallType.SPECIAL_OFFER)
                withContext(Dispatchers.Main) {
                }
                return
            }
            lastShownPaywall.add(currentPaywallInfo.paywallType)
            withContext(Dispatchers.Main) {
                requestPaywall(source)
            }
        }
    }

    override fun requestUpdate() {
        presenter.presentUpdate()
    }

    override fun trackApplicationOpenedFromNotificationEvent(notificationText: String) {
        mixpanelAnalytics.APPLICATION_OPENED_NOTIFICATION(notificationText)
    }

    override fun stopLoaderAnimation() {
        loaderMessageJob?.cancel()
        presenter.presentLoaderTitle("", false)
        presenter.presentLoaderMessage("")
    }

    override fun requestPaywallUpdate() {
        if (!initializationComplete) return
        launch(Dispatchers.IO) {
            paywallService.fetchCurrentPaywallInfo()
            withContext(Dispatchers.Main) {
                updatePaywallAndGiftBadges()
            }
            val source = when (navigationState) {
                TabItemState.JOURNEY -> Source.JOURNEY
                TabItemState.SPEAK -> Source.SPEAK
                TabItemState.WORDS -> Source.WORDS
                TabItemState.GRAMMAR -> Source.GRAMMAR
                TabItemState.WATCH -> Source.WATCH
            }
            checkAndShowPaywall(source)
        }
    }

    private fun updatePaywallAndGiftBadges() {
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo() ?: return
        // the plans page is removed, so its offer badge is never shown either
        presenter.hidePaywallBadge()
        if (currentPaywallInfo.isSubscribed && currentPaywallInfo.giftPromoList.isNotEmpty()) {
            val giftPromo = currentPaywallInfo.giftPromoList.first()
            if (!localStorage.getGiftPromoViewed(user.id, giftPromo.id)) {
                return
            }
            return
        }
    }

    override fun paywallBadgeTimeExpired() {
        launch(Dispatchers.IO) {
            paywallService.fetchCurrentPaywallInfo()
            withContext(Dispatchers.Main) {
                updatePaywallAndGiftBadges()
            }
        }
    }

    override fun requestPaywall(source: Source) {
        if (!com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity.PLANS_PAGE_ENABLED) return
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType ?: return
        if (paywallType == PaywallType.NONE) return
        if (paywallType == PaywallType.WINBACK_OFFER) {
            presenter.presentWinbackOffer(source, false)
        } else {
            presenter.presentPaywall(source)
        }
    }

    override fun firstLoadStarted() {
        updatePaywallAndGiftBadges()
    }

    override fun firstLoadCompleted() {
        launch(Dispatchers.IO) {
            if (openWordsToLearn) {
                openWordsToLearn = false
                paywallService.getCurrentPaywallInfo()?.paywallType?.let { lastShownPaywall.add(it) }
                withContext(Dispatchers.Main) {
                    requestWordsToLearn()
                }
                trackWidgetAppOpenedEvent(WidgetAppOpenedSource.PRACTICE)
            } else if (openJourneyTab) {
                openJourneyTab = false
                paywallService.getCurrentPaywallInfo()?.paywallType?.let { lastShownPaywall.add(it) }
                trackWidgetAppOpenedEvent(WidgetAppOpenedSource.STREAK)
            } else {
                checkAndShowPaywall(Source.START_APP)
            }
            withContext(Dispatchers.Main) {
                hideLoader()
                initializationComplete = true
            }
            internalAnalyticsV2.paywallLocale(paywallService.getCountryCode())
        }
    }

    override fun requestProfileStreak() {
        presenter.presentProfileStreak()
    }

    override fun requestWordsToLearn() {
        presenter.presentWordsToLearn()
    }

    override fun requestDailyWidgetUpdate() {
        launch(Dispatchers.IO) {
            DailyWordsWidget.updateWidgetsData(localStorage)
            withContext(Dispatchers.Main) {
                presenter.presentDailyWidgetUpdate()
            }
        }
    }

    override fun trackWidgetAppOpenedEvent(source: WidgetAppOpenedSource) {
        mixpanelAnalytics.WIDGET_APP_OPENED(source)
    }

    override fun requestNavigationState(state: TabItemState) {
        navigationState = state
        presenter.presentNavigationState(state)
    }

    var actionTask: Job? = null
    override fun actionStart() {
        actionTask = launch(Dispatchers.IO) {
            NetworkApi.INSTANCE.service.actionStart()
            actionTask = null
        }
    }
    override fun actionStop() {
        if (actionTask != null) {
            actionTask?.cancel()
            actionTask = null
        }
    }

    companion object {
        /** The "Welcome!" / "Welcome back!" title stays at least this long (ms), even if everything is ready sooner. */
        private const val MIN_WELCOME_MS = 5500L
        private val loaderMessages = listOf(
            "Personalizing content...",
            "Preparing interactive videos...",
            "Preparing your pronunciation pack...",
            "Translating subtitles...",
            "Adding music...",
            "Preparing awards...",
            "Getting video tips for you...",
            "Finishing touches (hopefully)!",
            "You are a few seconds early!",
            "Still faster than a Windows update...",
            "Want a joke while you wait?",
            "Here is a joke for you:",
            "Why are spiders so smart?",
            "They can find everything on the web!",
            "Still waiting? Oh oh!",
            "Did anyone tell you,",
            "you are extremely patient...",
            "Ok, here is another joke:",
            "Knock, knock",
            "Who's there?",
            "Interrupting cow",
            "Interrupting what?!",
            "MOO!",
            "Still waiting?",
            "Our bad, we'll fix it",
            "Here is another joke:",
            "Why was the cat sitting",
            "on the computer?",
            "It wanted to keep an eye on the mouse!",
            "Another one? Here you go:",
            "A man walks into a bar",
            "with a piece of asphalt",
            "under his arm and says:",
            "One beer, please, and one for the road!",
            "Still waiting?",
            "I would close the app by now...",
            "Patience truly is a virtue!",
            "Perhaps download the",
            "latest update instead?"
        )
    }
}
