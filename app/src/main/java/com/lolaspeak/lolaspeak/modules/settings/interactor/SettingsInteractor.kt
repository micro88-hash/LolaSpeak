package com.lolaspeak.lolaspeak.modules.settings.interactor

import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworkingInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworkingInput
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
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
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.Iterator
import kotlin.Unit
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class SettingsInteractor : SettingsInteractorInput, CoroutineScope {
    private var k: ,
    private var currentEnglishLevel: EnglishLevel
    private val englishLevelNetworking: EnglishLevelNetworkingInput
    private val familyPlanListNetworking: FamilyPlanListNetworkingInput
    private val giftPurchaseListNetworking: GiftPurchaseListNetworkingInput
    private var hasFamilyPlan: Boolean
    private var hasGiftPurchases: Boolean
    private val internalAnalytics: InternalAnalyticsInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val journeyNetworking: JourneyNetworkingInput
    private val localStorage: LocalStorageInput
    private val menuType: SettingsMenuType
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private var newJourneyFlow: Boolean
    private var notificationsPermissionGranted: Boolean
    private val paywallService: PaywallServiceInput
    private val presenter: SettingsPresenterInput
    private val remoteConfigService: RemoteConfigServiceInput
    private val settingsNetworking: SettingsNetworkingInput
    private var subscriptionData: SubscriptionData
    private val user: UserInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun SettingsInteractor(presenter: SettingsPresenterInput, settingsNetworking: SettingsNetworkingInput, englishLevelNetworking: EnglishLevelNetworkingInput, giftPurchaseListNetworking: GiftPurchaseListNetworkingInput, journeyNetworking: JourneyNetworkingInput, familyPlanListNetworking: FamilyPlanListNetworkingInput, internalAnalytics: InternalAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, mixpanelAnalytics: MixpanelAnalyticsInput, paywallService: PaywallServiceInput, localStorage: LocalStorageInput, remoteConfigService: RemoteConfigServiceInput, menuType: SettingsMenuType): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        settingsNetworking = settingsNetworking
        englishLevelNetworking = englishLevelNetworking
        giftPurchaseListNetworking = giftPurchaseListNetworking
        journeyNetworking = journeyNetworking
        familyPlanListNetworking = familyPlanListNetworking
        internalAnalytics = internalAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        mixpanelAnalytics = mixpanelAnalytics
        paywallService = paywallService
        localStorage = localStorage
        remoteConfigService = remoteConfigService
        menuType = menuType
        subscriptionData = SubscriptionData()
        currentEnglishLevel = EnglishLevel.INTERMEDIATE
        user = User()
    }
    fun initialize(notificationsPermissionGranted: Boolean): Unit {
        mixpanelAnalytics.SETTINGS_VIEW()
        notificationsPermissionGranted = notificationsPermissionGranted
        launch(this, Dispatchers.getIO(), null, SettingsInteractor$initialize$1(this, null), 2, null)
    }
    fun presentMenu(): Unit {
        boolean z
        val reviewAccountEmail: String = localStorage.getReviewAccountEmail()
        if (reviewAccountEmail.length() == 0) {
        reviewAccountEmail = user.getEmail()
        val str: String = reviewAccountEmail
        val id: String = user.getId()
        val settingsPresenterInput: SettingsPresenterInput = presenter
        val settingsMenuType: SettingsMenuType = menuType
        Intrinsics.checkNotNull(str)
        val z2: Boolean = true
        val z3: Boolean = false
        if (str.length() > 0) {
        z = true
        } else {
        z = true
        z2 = false
        if (localStorage.getNotificationIsEnabled() && notificationsPermissionGranted) {
        z3 = z
        val dailyNotificationTime: DailyNotificationTime = localStorage.getDailyNotificationTime()
        Intrinsics.checkNotNullExpressionValue(dailyNotificationTime, "getDailyNotificationTime(...)")
        settingsPresenterInput.presentMenu(settingsMenuType, z2, str, z3, dailyNotificationTime, BuildConfig.VERSION_NAME, 607, id, subscriptionData.isSubscribed(), hasGiftPurchases, newJourneyFlow, hasFamilyPlan)
    }
    fun requestAuthorization(email: String, packageName: String): Unit {
        Object obj
        if (ValidationHelper.INSTANCE.isValidEmail(email)) {
        presenter.presentButtonLoader(true)
        val it: Iterator<T> = remoteConfigService.getReviewAccounts().iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (equals(((ReviewAccount) obj).getEmail(), trim((CharSequence) email).toString(), true)) {
        break
        val reviewAccount: ReviewAccount = (ReviewAccount) obj
        if (reviewAccount != null) {
        localStorage.setReviewAccountEmail(reviewAccount.getEmail())
        presenter.presentMainActivity(false)
        } else {
        user.sendSignInLink(email, packageName, UserInput.AuthorizationCallback() {                     override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
        void success() {
        LocalStorageInput localStorageInput
        SettingsPresenterInput settingsPresenterInput
        SettingsPresenterInput settingsPresenterInput2
        localStorageInput = SettingsInteractor.localStorage
        localStorageInput.setEmailLinkAuthorization(email)
        settingsPresenterInput = SettingsInteractor.presenter
        settingsPresenterInput.presentButtonLoader(false)
        settingsPresenterInput2 = SettingsInteractor.presenter
        settingsPresenterInput2.presentSuccessEmailSent(email)
        launch(SettingsInteractor.this, Dispatchers.getIO(), null, SettingsInteractor$requestAuthorization$1$success$1(SettingsInteractor.this, email, null), 2, null)
        override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
        void failure(Exception e) {
        SettingsPresenterInput settingsPresenterInput
        settingsPresenterInput = SettingsInteractor.presenter
        settingsPresenterInput.presentButtonLoader(false)
        })
    }
    fun requestEnglishLevelActivity(): Unit {
        presenter.presentEnglishLevelActivity(currentEnglishLevel)
    }
    fun requestJourneySettingsActivity(): Unit {
        presenter.presentJourneySettingsActivity()
    }
    fun setSelectedEnglishLevel(selectedEnglishLevel: EnglishLevel): Unit {
        currentEnglishLevel = selectedEnglishLevel
    }
    fun requestChangeLanguageDialog(): Unit {
        mixpanelAnalytics.SETTINGS_PRESS_FIELD(SettingFieldName.LANGUAGE)
        if (Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE)) {
        presenter.presentChangeLanguageScreen()
        } else {
        presenter.presentLanguagesScreen(LanguagesScreenType.COMMON_LANGUAGE)
    }
    fun requestLogout(): Unit {
        presenter.presentLoaderState(true)
        launch(this, Dispatchers.getIO(), null, SettingsInteractor$requestLogout$1(this, null), 2, null)
    }
    override suspend fun performLogout(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: SettingsInteractor$performLogout$1 = (com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: SettingsInteractor$performLogout$1 = com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r5: InternalAnalyticsInput = r4.internalAnalytics
        r0.label = r3
        val r5: Any = r5.getTokenForUserIdChanging(r0)
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: String = (java.lang.String) r5
        val r0: LocalStorageInput = r4.localStorage
        if (r5 != 0) goto L48
        val r5: String = ""
        L48:
        r0.setTokenForUserIdChanging(r5)
        val r5: UserInput = r4.user
        val r0: SettingsInteractor$performLogout$2 = com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$2
        r0.<init>()
        val r0: UserInput$AuthorizationCallback = (com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback) r0
        r5.logout(r0)
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor.performLogout(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun openMainActivity(fromLogout: Boolean): Unit {
        presenter.presentMainActivity(fromLogout)
    }
    fun requestIssueReportModal(): Unit {
        presenter.presentIssueReportModal()
    }
    fun deleteAccount(): Unit {
        presenter.presentLoaderState(true)
        launch(this, Dispatchers.getIO(), null, SettingsInteractor$deleteAccount$1(this, null), 2, null)
    }
    fun cancelSubscription(): Unit {
        presenter.presentCancelSubscription()
        launch(this, Dispatchers.getIO(), null, SettingsInteractor$cancelSubscription$1(this, null), 2, null)
    }
    fun requestFaqList(): Unit {
        presenter.presentFaqList()
    }
    fun requestDailyWordsWidgetModal(): Unit {
        presenter.presentDailyWordsWidgetModal()
    }
    fun trackDailyWordsWidgetModalResult(result: Boolean): Unit {
        if (result) {
        mixpanelAnalytics.WIDGET_ADD(Source.SETTINGS)
        } else {
        mixpanelAnalytics.WIDGET_SKIP(Source.SETTINGS)
    }
    fun requestGiftPurchaseScreen(): Unit {
        presenter.presentGiftPurchaseScreen()
    }
    fun requestGiftPurchaseList(): Unit {
        presenter.presentGiftPurchaseList()
    }
    fun requestGiftActivationScreen(): Unit {
        presenter.presentGiftActivationScreen()
    }
    fun updateGiftPurchases(): Unit {
        launch(this, Dispatchers.getIO(), null, SettingsInteractor$updateGiftPurchases$1(this, null), 2, null)
    }
    fun requestFamilyPlanListScreen(): Unit {
        presenter.presentFamilyPlanListScreen()
    }
    fun requestFamilyPlanPaywall(): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        if (paywallType == null || paywallType == PaywallType.NONE) {
        return
        if (paywallType == PaywallType.WINBACK_OFFER) {
        presenter.presentWinbackOffer()
        } else {
        presenter.presentPaywall()
    }
    fun updateSubscriptionData(): Unit {
        launch(this, Dispatchers.getIO(), null, SettingsInteractor$updateSubscriptionData$1(this, null), 2, null)
    }
    fun requestNotificationStateChanged(isEnabled: Boolean): Unit {
        if (isEnabled) {
        presenter.requestNotification()
        return
        localStorage.setNotificationIsEnabled(false)
        presenter.disableNotification()
        launch(this, Dispatchers.getIO(), null, SettingsInteractor$requestNotificationStateChanged$1(this, null), 2, null)
    }
    fun requestNotificationTimeChanged(time: DailyNotificationTime): Unit {
        localStorage.setDailyNotificationTime(time)
        if (localStorage.getNotificationIsEnabled()) {
        presenter.disableNotification()
        presenter.requestNotification()
    }
    fun notificationPermissionCompleted(granted: Boolean): Unit {
        notificationsPermissionGranted = granted
        localStorage.setNotificationIsEnabled(granted)
        presentMenu()
        launch(this, Dispatchers.getIO(), null, SettingsInteractor$notificationPermissionCompleted$1(this, granted, null), 2, null)
    }
    override suspend fun saveNotifications(): Any {
        val saveNotifications: Any = settingsNetworking.saveNotifications(localStorage.getNotificationIsEnabled(), localStorage.getDailyNotificationTime().toString(), continuation)
        val saveNotifications: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? saveNotifications : Unit
    }
    fun requestSharePopup(): Unit {
        launch(this, Dispatchers.getIO(), null, SettingsInteractor$requestSharePopup$1(this, null), 2, null)
        presenter.presentSharePopup()
    }
    fun close(): Unit {
        presenter.close()
    }
}
