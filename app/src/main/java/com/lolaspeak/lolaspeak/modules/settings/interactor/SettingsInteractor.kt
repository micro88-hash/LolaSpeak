package com.lolaspeak.lolaspeak.modules.settings.interactor

import com.lolaspeak.lolaspeak.networking.OfflineMode
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworkingInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworkingInput
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType
import com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworkingInput
import com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SettingFieldName
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SettingsInteractor(
    private val presenter: SettingsPresenterInput,
    private val settingsNetworking: SettingsNetworkingInput,
    private val englishLevelNetworking: EnglishLevelNetworkingInput,
    private val giftPurchaseListNetworking: GiftPurchaseListNetworkingInput,
    private val journeyNetworking: JourneyNetworkingInput,
    private val familyPlanListNetworking: FamilyPlanListNetworkingInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val paywallService: PaywallServiceInput,
    private val localStorage: LocalStorageInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val menuType: SettingsMenuType
) : SettingsInteractorInput, CoroutineScope by MainScope() {

    private var newJourneyFlow: Boolean = false
    private var subscriptionData: SubscriptionData = SubscriptionData()
    private var hasGiftPurchases: Boolean = false
    private var hasFamilyPlan: Boolean = false
    private var notificationsPermissionGranted: Boolean = false
    private var currentEnglishLevel: EnglishLevel = EnglishLevel.INTERMEDIATE
    private val user: UserInput = User()

    override fun initialize(notificationsPermissionGranted: Boolean) {
        mixpanelAnalytics.SETTINGS_VIEW()
        this.notificationsPermissionGranted = notificationsPermissionGranted
        launch(Dispatchers.IO) {
            val subscriptionDataDeferred = async { paywallService.getSubscriptionData() }
            val usersLevelDeferred = async { englishLevelNetworking.getUsersLevel() }
            val giftPurchaseListDeferred = async { if (OfflineMode.enabled) null else giftPurchaseListNetworking.getGiftPurchaseList() }
            val journeyFlowDeferred = async { journeyNetworking.getJourneyFlowVersion() }
            val familyPlanDeferred = async { if (OfflineMode.enabled) null else familyPlanListNetworking.getFamilyplanData() }
            newJourneyFlow = journeyFlowDeferred.await()?.currentFlow == JourneyFlowType.V3
            subscriptionData = subscriptionDataDeferred.await()
            currentEnglishLevel = EnglishLevel.parse(usersLevelDeferred.await()?.level)
            hasGiftPurchases = !giftPurchaseListDeferred.await()?.purchases.isNullOrEmpty()
            val familyPlanAvailable = familyPlanDeferred.await()?.available == true
            hasFamilyPlan = remoteConfigService.featureFamilyPlanIsEnabled() && familyPlanAvailable
            withContext(Dispatchers.Main) {
                presentMenu()
                presenter.presentLoaderState(false)
            }
        }
    }

    private fun presentMenu() {
        var email = localStorage.reviewAccountEmail
        if (email.isEmpty()) {
            email = user.email
        }
        val userId = user.id
        presenter.presentMenu(
            menuType,
            email.isNotEmpty(),
            email,
            localStorage.notificationIsEnabled && notificationsPermissionGranted,
            localStorage.dailyNotificationTime,
            BuildConfig.VERSION_NAME,
            BuildConfig.VERSION_CODE,
            userId,
            subscriptionData.isSubscribed,
            hasGiftPurchases,
            newJourneyFlow,
            hasFamilyPlan
        )
    }

    override fun requestAuthorization(email: String, packageName: String) {
        if (!ValidationHelper.isValidEmail(email)) return
        presenter.presentButtonLoader(true)
        val reviewAccount = remoteConfigService.getReviewAccounts()
            .firstOrNull { account ->
                account.email.equals(email.trim(), ignoreCase = true)
            }
        if (reviewAccount != null) {
            localStorage.reviewAccountEmail = reviewAccount.email
            presenter.presentMainActivity(false)
            return
        }
        user.sendSignInLink(
            email,
            packageName,
            object : UserInput.AuthorizationCallback {
                override fun success() {
                    localStorage.emailLinkAuthorization = email
                    presenter.presentButtonLoader(false)
                    presenter.presentSuccessEmailSent(email)
                    launch(Dispatchers.IO) {
                        internalAnalyticsV2.signInTry(email)
                    }
                }

                override fun failure(e: Exception) {
                    presenter.presentButtonLoader(false)
                }
            }
        )
    }

    override fun requestEnglishLevelActivity() {
        presenter.presentEnglishLevelActivity(currentEnglishLevel)
    }

    override fun requestJourneySettingsActivity() {
        presenter.presentJourneySettingsActivity()
    }

    override fun setSelectedEnglishLevel(selectedEnglishLevel: EnglishLevel) {
        currentEnglishLevel = selectedEnglishLevel
    }

    override fun requestChangeLanguageDialog() {
        mixpanelAnalytics.SETTINGS_PRESS_FIELD(SettingFieldName.LANGUAGE)
        if (localStorage.currentLanguage == "en") {
            presenter.presentChangeLanguageScreen()
        } else {
            presenter.presentLanguagesScreen(LanguagesScreenType.COMMON_LANGUAGE)
        }
    }

    override fun requestLogout() {
        presenter.presentLoaderState(true)
        launch(Dispatchers.IO) {
            performLogout()
        }
    }

    private suspend fun performLogout() {
        val token = internalAnalytics.getTokenForUserIdChanging()
        localStorage.tokenForUserIdChanging = token ?: ""
        user.logout(
            object : UserInput.AuthorizationCallback {
                override fun success() {
                    localStorage.currentLanguage = ""
                    localStorage.currentLanguageName = ""
                    localStorage.secondLanguage = ""
                    localStorage.reviewAccountEmail = ""
                    openMainActivity(true)
                }

                override fun failure(e: Exception) {
                }
            }
        )
    }

    private fun openMainActivity(fromLogout: Boolean) {
        presenter.presentMainActivity(fromLogout)
    }

    override fun requestIssueReportModal() {
        presenter.presentIssueReportModal()
    }

    override fun deleteAccount() {
        presenter.presentLoaderState(true)
        launch(Dispatchers.IO) {
            settingsNetworking.deleteAccount()
            user.delete()
            performLogout()
        }
    }

    override fun cancelSubscription() {
        presenter.presentCancelSubscription()
        launch(Dispatchers.IO) {
            internalAnalytics.eventCancelSubscriptionView(0)
        }
    }

    override fun requestFaqList() {
        presenter.presentFaqList()
    }

    override fun requestDailyWordsWidgetModal() {
        presenter.presentDailyWordsWidgetModal()
    }

    override fun trackDailyWordsWidgetModalResult(result: Boolean) {
        if (result) {
            mixpanelAnalytics.WIDGET_ADD(Source.SETTINGS)
        } else {
            mixpanelAnalytics.WIDGET_SKIP(Source.SETTINGS)
        }
    }

    override fun requestGiftPurchaseScreen() {
        presenter.presentGiftPurchaseScreen()
    }

    override fun requestGiftPurchaseList() {
        presenter.presentGiftPurchaseList()
    }

    override fun requestGiftActivationScreen() {
        presenter.presentGiftActivationScreen()
    }

    override fun updateGiftPurchases() {
        if (OfflineMode.enabled) return
        launch(Dispatchers.IO) {
            hasGiftPurchases = !giftPurchaseListNetworking.getGiftPurchaseList()?.purchases.isNullOrEmpty()
            withContext(Dispatchers.Main) {
                presentMenu()
            }
        }
    }

    override fun requestFamilyPlanListScreen() {
        presenter.presentFamilyPlanListScreen()
    }

    override fun requestFamilyPlanPaywall() {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType != null && paywallType != PaywallType.NONE) {
            if (paywallType == PaywallType.WINBACK_OFFER)
                presenter.presentWinbackOffer()
            else
                presenter.presentPaywall()
        }
    }

    override fun updateSubscriptionData() {
        launch(Dispatchers.IO) {
            subscriptionData = paywallService.getSubscriptionData()
            withContext(Dispatchers.Main) {
                presentMenu()
            }
        }
    }

    override fun requestNotificationStateChanged(isEnabled: Boolean) {
        if (isEnabled) {
            presenter.requestNotification()
            return
        }
        localStorage.notificationIsEnabled = false
        presenter.disableNotification()
        launch(Dispatchers.IO) {
            saveNotifications()
        }
    }

    override fun requestNotificationTimeChanged(time: DailyNotificationTime) {
        localStorage.dailyNotificationTime = time
        if (localStorage.notificationIsEnabled) {
            presenter.disableNotification()
            presenter.requestNotification()
        }
    }

    override fun notificationPermissionCompleted(granted: Boolean) {
        notificationsPermissionGranted = granted
        localStorage.notificationIsEnabled = granted
        presentMenu()
        launch(Dispatchers.IO) {
            saveNotifications()
            internalAnalytics.eventNotificationEnabled(granted)
        }
    }

    private suspend fun saveNotifications() {
        settingsNetworking.saveNotifications(
            localStorage.notificationIsEnabled,
            localStorage.dailyNotificationTime.toString()
        )
    }

    override fun requestSharePopup() {
        launch(Dispatchers.IO) {
            mixpanelAnalytics.SETTINGS_PRESS_FIELD(SettingFieldName.INVITE)
            internalAnalyticsV2.pressInvite()
        }
        presenter.presentSharePopup()
    }

    override fun close() {
        presenter.close()
    }
}
