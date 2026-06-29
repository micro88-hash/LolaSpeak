package com.lolaspeak.lolaspeak.modules.winbackoffer.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.winbackoffer.networking.WinbackOfferNetworkingInput
import com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.revenuecat.purchases.Package
import java.text.NumberFormat
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.List
import java.util.UUID
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class WinbackOfferInteractor : WinbackOfferInteractorInput, CoroutineScope {
    private var k: ,
    private var activitySource: Source
    private var cancellationReasons: List<UserComplaintReasonItem>
    private val episodeName: String
    private val internalAnalytics: InternalAnalyticsInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val isFirstOffer: Boolean
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: WinbackOfferNetworkingInput
    private var paywallActivitiesCount: Int
    private val paywallService: PaywallServiceInput
    private val paywallSessionId: String
    private val presenter: WinbackOfferPresenterInput
    private var reasonText: String
    private val remoteConfigService: RemoteConfigServiceInput
    private var startTimeMillis: Long
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun WinbackOfferInteractor(presenter: WinbackOfferPresenterInput, networking: WinbackOfferNetworkingInput, paywallService: PaywallServiceInput, internalAnalytics: InternalAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput, remoteConfigService: RemoteConfigServiceInput, activitySource: Source, episodeName: String, z: Boolean): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        paywallService = paywallService
        internalAnalytics = internalAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        remoteConfigService = remoteConfigService
        activitySource = activitySource
        episodeName = episodeName
        isFirstOffer = z
        val listOf: List = listOf((Object[]) UserComplaintReason[]{UserComplaintReason.TOO_DIFFICULT, UserComplaintReason.DID_NOT_LIKE_THE_QUALITY, UserComplaintReason.TOO_EXPENSIVE, UserComplaintReason.NOT_READY_TO_SUBSCRIBE, UserComplaintReason.TECHNICAL_ISSUES})
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(listOf, 10))
        val it: Iterator = listOf.iterator()
        while (it.hasNext()) {
        arrayList.add(UserComplaintReasonItem((UserComplaintReason) it.next(), false))
        cancellationReasons = arrayList
        val uuid: String = UUID.randomUUID().toString()
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)")
        paywallSessionId = uuid
        reasonText = ""
        startTimeMillis = System.currentTimeMillis()
    }
    fun initialize(): Unit {
        if (isFirstOffer) {
        activitySource = Source.WINBACK
        presenter.presentCancellationReasons(cancellationReasons)
        } else {
        presenter.presentLoaderState(true)
        presenter.presentOnlyOffer()
        val winbackOfferPresenterInput: WinbackOfferPresenterInput = presenter
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        winbackOfferPresenterInput.presentOfferTimer(currentPaywallInfo != null ? currentPaywallInfo.getOfferExpiresMillis() : 0L)
        trackPaywallOpenEvent()
        processSubscriptionData()
    }
    fun trackPaywallOpenEvent(): Unit {
        launch(this, Dispatchers.getIO(), null, WinbackOfferInteractor$trackPaywallOpenEvent$1(this, null), 2, null)
    }
    fun processSubscriptionData(): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo != null) {
        val paywallServiceInput: PaywallServiceInput = paywallService
        val currentLanguage: String = localStorage.getCurrentLanguage()
        Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)")
        val priceFormatter: NumberFormat = paywallServiceInput.getPriceFormatter(currentLanguage)
        val winbackOfferPrice: Float = currentPaywallInfo.getPrices().getWinbackOfferPrice()
        val format: String = priceFormatter.format(Float.valueOf(winbackOfferPrice))
        val format2: String = priceFormatter.format(Float.valueOf(winbackOfferPrice / 13.0f))
        presenter.presentDiscountImage(currentPaywallInfo.getCurrentDiscount())
        if (!isFirstOffer) {
        presenter.presentDiscountImageAnimation()
        val winbackOfferPresenterInput: WinbackOfferPresenterInput = presenter
        Intrinsics.checkNotNull(format)
        winbackOfferPresenterInput.presentFullPrice(format)
        val winbackOfferPresenterInput2: WinbackOfferPresenterInput = presenter
        Intrinsics.checkNotNull(format2)
        winbackOfferPresenterInput2.presentPricePerWeek(format2)
        presenter.presentLoaderState(false)
        return
        close()
    }
    fun requestFeedbackScreen(): Unit {
        presenter.presentFeedbackScreen()
    }
    fun reasonTextChanged(text: String): Unit {
        reasonText = text
        checkContinueButton()
    }
    fun reasonSelected(model: UserComplaintReasonItem): Unit {
        Object obj
        val list: List = toList(cancellationReasons)
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator = list.iterator()
        while (true) {
        obj = null
        if (!it.hasNext()) {
        break
        } else {
        arrayList.add(UserComplaintReasonItem.copy$default((UserComplaintReasonItem) it.next(), null, false, 3, null))
        val arrayList2: ArrayList = arrayList
        cancellationReasons = arrayList2
        val it2: Iterator = arrayList2.iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        val next: Any = it2.next()
        if (((UserComplaintReasonItem) next).getReason() == model.getReason()) {
        obj = next
        break
        val userComplaintReasonItem: UserComplaintReasonItem = (UserComplaintReasonItem) obj
        if (userComplaintReasonItem != null) {
        userComplaintReasonItem.setSelected(!model.isSelected())
        presenter.presentCancellationReasons(cancellationReasons)
        checkContinueButton()
    }
    fun requestSubscriptionScreen(): Unit {
        val winbackOfferInteractor: WinbackOfferInteractor = this
        launch(winbackOfferInteractor, Dispatchers.getIO(), null, WinbackOfferInteractor$requestSubscriptionScreen$1(this, null), 2, null)
        launch(winbackOfferInteractor, Dispatchers.getIO(), null, WinbackOfferInteractor$requestSubscriptionScreen$2(this, null), 2, null)
        startTimeMillis = System.currentTimeMillis()
        trackPaywallOpenEvent()
        presenter.presentOfferTimer(System.currentTimeMillis() + 14400000)
        presenter.presentSubscriptionScreen()
        presenter.presentDiscountImageAnimation()
        presenter.presentGratitudeBanner()
    }
    fun requestPrivacyPolicy(): Unit {
        presenter.presentPrivacyPolicy()
    }
    fun requestTermsAndConditions(): Unit {
        presenter.presentTermsAndConditions()
    }
    fun requestPayment(activity: Activity): Unit {
        PaywallInfo.ProductPackageData products
        paywallActivitiesCount++
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val winbackOfferPackage: Package = (currentPaywallInfo == null || (products = currentPaywallInfo.getProducts()) == null) ? null : products.getWinbackOfferPackage()
        if (winbackOfferPackage != null) {
        mixpanelAnalytics.PAYWALL_PRESS_PURCHASE(activitySource, PaywallType.WINBACK_OFFER.getAnalyticsName(), "")
        launch(this, Dispatchers.getIO(), null, WinbackOfferInteractor$requestPayment$1(this, activity, winbackOfferPackage, null), 2, null)
    }
    fun trackCloseEvent(): Unit {
        mixpanelAnalytics.PAYWALL_CLOSE()
    }
    fun checkContinueButton(): Unit {
        boolean z
        if (trim((CharSequence) reasonText).toString().length() <= 0) {
        val list: List<UserComplaintReasonItem> = cancellationReasons
        if (!(list instanceof Collection) || !list.isEmpty()) {
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        if (((UserComplaintReasonItem) it.next()).isSelected()) {
        z = false
        presenter.presentFeedbackNextButtonState(z)
        z = true
        presenter.presentFeedbackNextButtonState(z)
    }
    fun close(): Unit {
        launch(this, Dispatchers.getIO(), null, WinbackOfferInteractor$close$1(this, null), 2, null)
        presenter.close()
    }
}
