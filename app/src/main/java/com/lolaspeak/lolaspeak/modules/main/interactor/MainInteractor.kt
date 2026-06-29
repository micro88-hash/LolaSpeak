package com.lolaspeak.lolaspeak.modules.main.interactor

import android.net.Uri
import com.google.firebase.auth.EmailAuthProvider
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
import com.lolaspeak.lolaspeak.modules.main.model.OnboardingStartScreen
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.main.networking.MainNetworkingInput
import com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.LinkedHashSet
import java.util.List
import java.util.Set
import java.util.concurrent.CancellationException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class MainInteractor : MainInteractorInput, CoroutineScope {
    private var k: ,
    private val loaderMessages: List<String>
    override suspend fun checkSoftAndForceUpdate(): Any {
        /*
        r5 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: MainInteractor$checkSoftAndForceUpdate$1 = (com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: MainInteractor$checkSoftAndForceUpdate$1 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$1
        r0.<init>(r5, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 2
        r4 = 1
        if (r2 == 0) goto L39
        if (r2 == r4) goto L35
        if (r2 != r3) goto L2d
        kotlin.ResultKt.throwOnFailure(r6)
        goto L74
        L2d:
        val r5: IllegalStateException = java.lang.IllegalStateException
        val r6: String = "call to 'resume' before 'invoke' with coroutine"
        r5.<init>(r6)
        throw r5
        L35:
        kotlin.ResultKt.throwOnFailure(r6)
        goto L47
        L39:
        kotlin.ResultKt.throwOnFailure(r6)
        val r6: RemoteConfigServiceInput = r5.remoteConfigService
        r0.label = r4
        val r6: Any = r6.fetch(r0)
        if (r6 != r1) goto L47
        goto L73
        L47:
        val r6: MixpanelAnalyticsInput = r5.mixpanelAnalytics
        val r2: RemoteConfigServiceInput = r5.remoteConfigService
        val r2: List = r2.getInactiveEvents()
        r6.setInactiveEvents(r2)
        val r6: MixpanelAnalyticsInput = r5.mixpanelAnalytics
        val r2: RemoteConfigServiceInput = r5.remoteConfigService
        val r2: Boolean = r2.isMixpanelEnabled()
        r6.setMixpanelEnabled(r2)
        val r6: MainCoroutineDispatcher = kotlinx.coroutines.Dispatchers.getMain()
        val r6: CoroutineContext = (kotlin.coroutines.CoroutineContext) r6
        val r2: MainInteractor$checkSoftAndForceUpdate$2 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$2
        r4 = 0
        r2.<init>(r5, r4)
        val r2: Function2 = (kotlin.jvm.functions.Function2) r2
        r0.label = r3
        val r5: Any = kotlinx.coroutines.withContext(r6, r2, r0)
        if (r5 != r1) goto L74
        L73:
        return r1
        L74:
        val r5: Unit = kotlin.Unit
        return r5
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.checkSoftAndForceUpdate(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun requestContinueWithoutUpdate(): Unit {
        launch(this, Dispatchers.getIO(), null, MainInteractor$requestContinueWithoutUpdate$1(this, null), 2, null)
    }
    override suspend fun updateStatusChecked(): Any {
        OnboardingStartScreen onboardingStartScreen
        val uri: Uri = emailAuthLink
        if (uri != null) {
        val authorizeByEmailLink: Any = authorizeByEmailLink(uri, continuation)
        val authorizeByEmailLink: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? authorizeByEmailLink : Unit
        val reviewAccountEmail: String = localStorage.getReviewAccountEmail()
        Intrinsics.checkNotNullExpressionValue(reviewAccountEmail, "getReviewAccountEmail(...)")
        if (reviewAccountEmail.length() > 0) {
        onboardingStartScreen = OnboardingStartScreen.LANGUAGES
        } else {
        onboardingStartScreen = OnboardingStartScreen.GET_STARTED
        val checkOnboardingFlow: Any = checkOnboardingFlow(onboardingStartScreen, continuation)
        val checkOnboardingFlow: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? checkOnboardingFlow : Unit
    }
    override suspend fun checkOnboardingFlow(r11: OnboardingStartScreen): Any {
        /*
        Method dump skipped, instructions count: 333
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.checkOnboardingFlow(com.lolaspeak.lolaspeak.modules.main.model.OnboardingStartScreen, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun updateSelectedLanguages(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$updateSelectedLanguages$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: MainInteractor$updateSelectedLanguages$1 = (com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$updateSelectedLanguages$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: MainInteractor$updateSelectedLanguages$1 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$updateSelectedLanguages$1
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
        val r5: LanguagesNetworkingInput = r4.languagesNetworking
        r0.label = r3
        val r5: Any = r5.getSelectedLanguages(r0)
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: SelectedLanguagesResponse = (com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse) r5
        if (r5 == 0) goto L86
        val r0: UsersLanguage = r5.getLanguage()
        val r1: String = ""
        if (r0 == 0) goto L61
        val r2: LocalStorageInput = r4.localStorage
        val r3: String = r0.getIso()
        r2.setCurrentLanguage(r3)
        val r2: LocalStorageInput = r4.localStorage
        val r0: String = r0.getName()
        if (r0 != 0) goto L5e
        r0 = r1
        L5e:
        r2.setCurrentLanguageName(r0)
        L61:
        val r0: LocalStorageInput = r4.localStorage
        val r2: UsersLanguage = r5.getSecondLanguage()
        if (r2 == 0) goto L6f
        val r2: String = r2.getIso()
        if (r2 != 0) goto L70
        L6f:
        r2 = r1
        L70:
        r0.setSecondLanguage(r2)
        val r4: LocalStorageInput = r4.localStorage
        val r5: UsersLanguage = r5.getSecondLanguage()
        if (r5 == 0) goto L83
        val r5: String = r5.getName()
        if (r5 != 0) goto L82
        goto L83
        L82:
        r1 = r5
        L83:
        r4.setSecondLanguageName(r1)
        L86:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.updateSelectedLanguages(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun playLoaderMessageAnimation(): Unit {
        Job launch$default
        val job: Job = loaderMessageJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getMain(), null, MainInteractor$playLoaderMessageAnimation$1(this, null), 2, null)
        loaderMessageJob = launch$default
    }
    fun requestAuthorizeByEmailLink(emailLink: Uri): Unit {
        launch(this, Dispatchers.getIO(), null, MainInteractor$requestAuthorizeByEmailLink$1(this, emailLink, null), 2, null)
    }
    override suspend fun authorizeByEmailLink(r11: Uri): Any {
        /*
        Method dump skipped, instructions count: 444
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.authorizeByEmailLink(android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun changeUserIdForAnalytics(): Any {
        /*
        r5 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$changeUserIdForAnalytics$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: MainInteractor$changeUserIdForAnalytics$1 = (com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$changeUserIdForAnalytics$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: MainInteractor$changeUserIdForAnalytics$1 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$changeUserIdForAnalytics$1
        r0.<init>(r5, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r6)
        goto L5c
        L2a:
        val r5: IllegalStateException = java.lang.IllegalStateException
        val r6: String = "call to 'resume' before 'invoke' with coroutine"
        r5.<init>(r6)
        throw r5
        L32:
        kotlin.ResultKt.throwOnFailure(r6)
        val r6: LocalStorageInput = r5.localStorage
        val r6: String = r6.getTokenForUserIdChanging()
        val r2: String = "getTokenForUserIdChanging(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
        val r6: CharSequence = (java.lang.CharSequence) r6
        val r6: Int = r6.length()
        if (r6 <= 0) goto L63
        val r6: InternalAnalyticsInput = r5.internalAnalytics
        val r4: LocalStorageInput = r5.localStorage
        val r4: String = r4.getTokenForUserIdChanging()
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
        r0.label = r3
        val r6: Any = r6.changeUserId(r4, r0)
        if (r6 != r1) goto L5c
        return r1
        L5c:
        val r5: LocalStorageInput = r5.localStorage
        val r6: String = ""
        r5.setTokenForUserIdChanging(r6)
        L63:
        val r5: Unit = kotlin.Unit
        return r5
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.changeUserIdForAnalytics(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun hideLoader(): Unit {
        presenter.hideLoader()
    }
    fun initializeTabsUI(): Unit {
        presenter.presentTabs()
    }
    override suspend fun emailLinkAuthorizationComplete(r9: Boolean): Any {
        /*
        Method dump skipped, instructions count: 412
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.emailLinkAuthorizationComplete(boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun successScreenVideoFinished(): Unit {
        presenter.presentLoaderTitle("", true)
        launch(this, Dispatchers.getIO(), null, MainInteractor$successScreenVideoFinished$1(this, null), 2, null)
    }
    override suspend fun checkAndShowPaywall(r9: Source): Any {
        /*
        Method dump skipped, instructions count: 317
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.checkAndShowPaywall(com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun requestUpdate(): Unit {
        presenter.presentUpdate()
    }
    fun trackApplicationOpenedFromNotificationEvent(notificationText: String): Unit {
        mixpanelAnalytics.APPLICATION_OPENED_NOTIFICATION(notificationText)
    }
    fun stopLoaderAnimation(): Unit {
        val job: Job = loaderMessageJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        presenter.presentLoaderTitle("", false)
        presenter.presentLoaderMessage("")
    }
    fun requestPaywallUpdate(): Unit {
        if (initializationComplete) {
        launch(this, Dispatchers.getIO(), null, MainInteractor$requestPaywallUpdate$1(this, null), 2, null)
    }
    fun updatePaywallAndGiftBadges(): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo != null) {
        if (currentPaywallInfo.getPaywallType() == PaywallType.NONE) {
        presenter.hidePaywallBadge()
        } else {
        presenter.showPaywallBadge(currentPaywallInfo.getPaywallType(), currentPaywallInfo.getAnnualFreeTrial().isAvailable(), currentPaywallInfo.getOfferExpiresMillis(), currentPaywallInfo.getCurrentDiscount())
        if (currentPaywallInfo.getIsSubscribed() && !currentPaywallInfo.getGiftPromoList().isEmpty()) {
        val giftPromo: GiftPromo = (GiftPromo) first((List) currentPaywallInfo.getGiftPromoList())
        if (!localStorage.getGiftPromoViewed(user.getId(), giftPromo.getId())) {
        val mainPresenterInput: MainPresenterInput = presenter
        val image: String = giftPromo.getImage()
        if (image == null) {
        image = ""
        mainPresenterInput.showGiftBadge(image, giftPromo.getTitle())
        return
        presenter.hideGiftBadge()
        return
        presenter.hideGiftBadge()
    }
    fun paywallBadgeTimeExpired(): Unit {
        launch(this, Dispatchers.getIO(), null, MainInteractor$paywallBadgeTimeExpired$1(this, null), 2, null)
    }
    fun requestPaywall(source: Source): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        if (paywallType == null || paywallType == PaywallType.NONE) {
        return
        if (paywallType == PaywallType.WINBACK_OFFER) {
        presenter.presentWinbackOffer(source, false)
        } else {
        presenter.presentPaywall(source)
    }
    fun firstLoadStarted(): Unit {
        updatePaywallAndGiftBadges()
    }
    fun firstLoadCompleted(): Unit {
        launch(this, Dispatchers.getIO(), null, MainInteractor$firstLoadCompleted$1(this, null), 2, null)
    }
    fun requestProfileStreak(): Unit {
        presenter.presentProfileStreak()
    }
    fun requestWordsToLearn(): Unit {
        presenter.presentWordsToLearn()
    }
    fun requestDailyWidgetUpdate(): Unit {
        launch(this, Dispatchers.getIO(), null, MainInteractor$requestDailyWidgetUpdate$1(this, null), 2, null)
    }
    fun trackWidgetAppOpenedEvent(source: WidgetAppOpenedSource): Unit {
        mixpanelAnalytics.WIDGET_APP_OPENED(source)
    }
    fun requestNavigationState(state: TabItemState): Unit {
        navigationState = state
        presenter.presentNavigationState(state)
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun getLoaderMessages(): List<String> {
        return MainInteractor.loaderMessages
    }
}
