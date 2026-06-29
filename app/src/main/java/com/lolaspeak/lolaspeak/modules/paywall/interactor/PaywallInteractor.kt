package com.lolaspeak.lolaspeak.modules.paywall.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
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
import java.util.UUID
import kotlin.Lazy
import kotlin.LazyKt
import kotlin.NoWhenBranchMatchedException
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.functions.Function0
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class PaywallInteractor : PaywallInteractorInput, CoroutineScope {
    private var k: ,
    private val activitySource: Source
    private val episodeName: String
    private val internalAnalytics: InternalAnalyticsInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val isDualOptionPaywall: Boolean
    private val isWeeklyThreeMonthTest: Lazy
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private var offerDuration: OfferDuration
    private var paywallActivitiesCount: Int
    private val paywallService: PaywallServiceInput
    private val paywallSessionId: String
    private val presenter: PaywallPresenterInput
    private val remoteConfigService: RemoteConfigServiceInput
    private var scrollEventTracked: Boolean
    private val startTimeMillis: Long
    private var mv: 3,
    private var iArr: Array<Int>
    private var iArr2: Array<Int>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun PaywallInteractor(presenter: PaywallPresenterInput, paywallService: PaywallServiceInput, internalAnalytics: InternalAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput, remoteConfigService: RemoteConfigServiceInput, activitySource: Source, episodeName: String): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        paywallService = paywallService
        internalAnalytics = internalAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        remoteConfigService = remoteConfigService
        activitySource = activitySource
        episodeName = episodeName
        val uuid: String = UUID.randomUUID().toString()
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)")
        paywallSessionId = uuid
        startTimeMillis = System.currentTimeMillis()
        isDualOptionPaywall = true
        isWeeklyThreeMonthTest = lazy(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        boolean isWeeklyThreeMonthTest_delegate$lambda$0
        isWeeklyThreeMonthTest_delegate$lambda$0 = PaywallInteractor.isWeeklyThreeMonthTest_delegate$lambda$0(PaywallInteractor.this)
        return Boolean.valueOf(isWeeklyThreeMonthTest_delegate$lambda$0)
        })
        offerDuration = OfferDuration.ANNUAL
    }
    fun isWeeklyThreeMonthTest(): Boolean {
        return ((Boolean) isWeeklyThreeMonthTest.getValue()).booleanValue()
    }
    fun initialize(): Unit {
        PaywallType paywallType
        PaywallInfo.FreeTrialData annualFreeTrial
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo == null || (paywallType = currentPaywallInfo.getPaywallType()) == null) {
        paywallType = PaywallType.NONE
        val isAvailable: Boolean = (currentPaywallInfo == null || (annualFreeTrial = currentPaywallInfo.getAnnualFreeTrial()) == null) ? false : annualFreeTrial.isAvailable()
        offerDuration = (isWeeklyThreeMonthTest() && isAvailable) ? OfferDuration.THREE_MONTH : OfferDuration.ANNUAL
        val paywallInteractor: PaywallInteractor = this
        launch(paywallInteractor, Dispatchers.getIO(), null, PaywallInteractor$initialize$1(this, paywallType, null), 2, null)
        val i: Int = WhenMappings.$EnumSwitchMapping$0[paywallType.ordinal()]
        if (i == 1) {
        presenter.presentFullPriceOfferScreen(isAvailable, isDualOptionPaywall)
        } else if (i == 2) {
        presenter.presentSpecialOfferScreen()
        val offerExpiresMillis: Long = currentPaywallInfo != null ? currentPaywallInfo.getOfferExpiresMillis() : 0L
        if (offerExpiresMillis > 0) {
        presenter.presentOfferTimer(offerExpiresMillis)
        } else if (i == 3) {
        launch(paywallInteractor, Dispatchers.getIO(), null, PaywallInteractor$initialize$2(this, null), 2, null)
        presenter.presentBestOfferScreen()
        } else {
        requestClose()
        return
        processSubscriptionData()
    }
    fun processSubscriptionData(): Unit {
        float baseMonthlyPrice
        float baseAnnualPrice
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo != null) {
        val paywallServiceInput: PaywallServiceInput = paywallService
        val currentLanguage: String = localStorage.getCurrentLanguage()
        Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)")
        val priceFormatter: NumberFormat = paywallServiceInput.getPriceFormatter(currentLanguage)
        val isAvailable: Boolean = currentPaywallInfo.getAnnualFreeTrial().isAvailable()
        val z: Boolean = isWeeklyThreeMonthTest() && isAvailable
        if (currentPaywallInfo.getPaywallType() != PaywallType.FREE_TRIAL) {
        baseMonthlyPrice = currentPaywallInfo.getPrices().getBaseMonthlyPrice()
        } else if (z) {
        baseMonthlyPrice = currentPaywallInfo.getPrices().getBaseWeeklyPrice()
        } else {
        baseMonthlyPrice = currentPaywallInfo.getPrices().getBaseThreeMonthPrice()
        val format: String = priceFormatter.format(Float.valueOf(baseMonthlyPrice))
        val i: Int = WhenMappings.$EnumSwitchMapping$0[currentPaywallInfo.getPaywallType().ordinal()]
        if (i != 1) {
        if (i == 2) {
        baseAnnualPrice = currentPaywallInfo.getPrices().getSpecialOfferPrice()
        } else {
        baseAnnualPrice = i != 3 ? 0.0f : currentPaywallInfo.getPrices().getBestOfferPrice()
        } else if (z) {
        baseAnnualPrice = currentPaywallInfo.getPrices().getBaseThreeMonthPrice()
        } else {
        baseAnnualPrice = currentPaywallInfo.getPrices().getBaseAnnualPrice()
        val format2: String = priceFormatter.format(Float.valueOf(baseAnnualPrice))
        val format3: String = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseAnnualPrice()))
        if (currentPaywallInfo.getPaywallType() != PaywallType.FREE_TRIAL) {
        if (currentPaywallInfo.getPaywallType() == PaywallType.SPECIAL_OFFER) {
        val format4: String = priceFormatter.format(Float.valueOf(baseAnnualPrice / 12))
        val paywallPresenterInput: PaywallPresenterInput = presenter
        val currentPaywallInfo2: PaywallInfo = paywallService.getCurrentPaywallInfo()
        paywallPresenterInput.presentDiscountAnimation(currentPaywallInfo2 != null ? currentPaywallInfo2.getCurrentDiscount() : 0)
        val paywallPresenterInput2: PaywallPresenterInput = presenter
        val offerDuration: OfferDuration = OfferDuration.MONTHLY
        Intrinsics.checkNotNull(format)
        val offerDuration2: OfferDuration = OfferDuration.ANNUAL
        Intrinsics.checkNotNull(format2)
        Intrinsics.checkNotNull(format3)
        Intrinsics.checkNotNull(format4)
        paywallPresenterInput2.presentSpecialOfferData(offerDuration, format, offerDuration2, format2, format3, format4)
        return
        if (currentPaywallInfo.getPaywallType() == PaywallType.BEST_OFFER) {
        val paywallPresenterInput3: PaywallPresenterInput = presenter
        val currentPaywallInfo3: PaywallInfo = paywallService.getCurrentPaywallInfo()
        paywallPresenterInput3.presentDiscountAnimation(currentPaywallInfo3 != null ? currentPaywallInfo3.getCurrentDiscount() : 0)
        val paywallPresenterInput4: PaywallPresenterInput = presenter
        Intrinsics.checkNotNull(format2)
        Intrinsics.checkNotNull(format3)
        paywallPresenterInput4.presentBestOfferData(format2, format3)
        return
        return
        if (z) {
        val offerDuration3: OfferDuration = OfferDuration.WEEKLY
        val format5: String = priceFormatter.format(Float.valueOf(baseMonthlyPrice))
        val days: Int = currentPaywallInfo.getWeeklyFreeTrial().getDays()
        val offerDuration4: OfferDuration = OfferDuration.THREE_MONTH
        val format6: String = priceFormatter.format(Float.valueOf(baseAnnualPrice / 13))
        val days2: Int = currentPaywallInfo.getThreeMonthFreeTrial().getDays()
        val paywallPresenterInput5: PaywallPresenterInput = presenter
        Intrinsics.checkNotNull(format)
        Intrinsics.checkNotNull(format5)
        Intrinsics.checkNotNull(format2)
        Intrinsics.checkNotNull(format6)
        paywallPresenterInput5.presentFullPriceOfferData(offerDuration3, format, format5, days, offerDuration4, format2, format6, days2, remoteConfigService.showLongSubscribeButtonText())
        presenter.presentFreeTrialContinueButton(days2, remoteConfigService.showLongSubscribeButtonText())
        return
        val offerDuration5: OfferDuration = OfferDuration.THREE_MONTH
        val format7: String = priceFormatter.format(Float.valueOf(baseMonthlyPrice / 3))
        val days3: Int = currentPaywallInfo.getThreeMonthFreeTrial().getDays()
        val offerDuration6: OfferDuration = OfferDuration.ANNUAL
        val format8: String = priceFormatter.format(Float.valueOf(baseAnnualPrice / 12))
        val days4: Int = currentPaywallInfo.getAnnualFreeTrial().getDays()
        val paywallPresenterInput6: PaywallPresenterInput = presenter
        Intrinsics.checkNotNull(format)
        Intrinsics.checkNotNull(format7)
        Intrinsics.checkNotNull(format2)
        Intrinsics.checkNotNull(format8)
        paywallPresenterInput6.presentFullPriceOfferData(offerDuration5, format, format7, days3, offerDuration6, format2, format8, days4, remoteConfigService.showLongSubscribeButtonText())
        if (isAvailable) {
        presenter.presentFreeTrialContinueButton(days4, remoteConfigService.showLongSubscribeButtonText())
        return
        } else {
        presenter.presentSubscribeButton()
        return
        requestClose()
    }
    fun requestPayment(activity: Activity): Unit {
        PaywallInfo.ProductPackageData products
        PaywallType paywallType
        PaywallInfo.ProductPackageData products2
        PaywallInfo.ProductPackageData products3
        paywallActivitiesCount++
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val i: Int = WhenMappings.$EnumSwitchMapping$1[offerDuration.ordinal()]
        val r2: Package = null
        if (i != 1) {
        if (i != 2) {
        if (i != 3) {
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        val paywallType2: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        val i2: Int = paywallType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[paywallType2.ordinal()]
        if (i2 == 1) {
        r2 = currentPaywallInfo.getProducts().getBaseAnnualPackage()
        } else if (i2 == 2) {
        r2 = currentPaywallInfo.getProducts().getSpecialOfferPackage()
        } else if (i2 == 3) {
        r2 = currentPaywallInfo.getProducts().getBestOfferPackage()
        } else if (currentPaywallInfo != null && (products3 = currentPaywallInfo.getProducts()) != null) {
        r2 = products3.getBaseThreeMonthPackage()
        } else if (currentPaywallInfo != null && (products2 = currentPaywallInfo.getProducts()) != null) {
        r2 = products2.getBaseMonthlyPackage()
        } else if (currentPaywallInfo != null && (products = currentPaywallInfo.getProducts()) != null) {
        r2 = products.getBaseWeeklyPackage()
        val r7: Package = r2
        if (r7 != null) {
        if (currentPaywallInfo == null || (paywallType = currentPaywallInfo.getPaywallType()) == null) {
        paywallType = PaywallType.NONE
        val paywallType3: PaywallType = paywallType
        mixpanelAnalytics.PAYWALL_PRESS_PURCHASE(activitySource, paywallType3.getAnalyticsName(), offerDuration.name())
        launch(this, Dispatchers.getIO(), null, PaywallInteractor$requestPayment$1(currentPaywallInfo, paywallType3, this, activity, r7, null), 2, null)
    }
    fun requestPaywallOptionsModal(): Unit {
        presenter.presentPaywallOptionsModal()
    }
    fun requestOfferByDuration(offerDuration: OfferDuration): Unit {
        PaywallType paywallType
        val z: Boolean = offerDuration == offerDuration
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo == null || (paywallType = currentPaywallInfo.getPaywallType()) == null) {
        paywallType = PaywallType.NONE
        mixpanelAnalytics.PAYWALL_TAPPED_OPTION(activitySource, paywallType.getAnalyticsName(), episodeName, offerDuration.name(), z)
        if (z) {
        presenter.presentRepeatTap()
        } else {
        paywallActivitiesCount++
        offerDuration = offerDuration
    }
    fun resetOfferDuration(): Unit {
        PaywallInfo.FreeTrialData annualFreeTrial
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val z: Boolean = false
        val isAvailable: Boolean = (currentPaywallInfo == null || (annualFreeTrial = currentPaywallInfo.getAnnualFreeTrial()) == null) ? false : annualFreeTrial.isAvailable()
        if (isWeeklyThreeMonthTest() && isAvailable) {
        z = true
        if (isDualOptionPaywall && isAvailable) {
        val currentPaywallInfo2: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if ((currentPaywallInfo2 != null ? currentPaywallInfo2.getPaywallType() : null) != PaywallType.SPECIAL_OFFER) {
        return
        offerDuration = z ? OfferDuration.THREE_MONTH : OfferDuration.ANNUAL
    }
    fun requestPrivacyPolicy(): Unit {
        presenter.presentPrivacyPolicy()
    }
    fun requestTermsAndConditions(): Unit {
        presenter.presentTermsAndConditions()
    }
    fun closeButtonClick(): Unit {
        mixpanelAnalytics.PAYWALL_CLOSE()
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if ((currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null) == PaywallType.BEST_OFFER) {
        presenter.presentConfirmationAlert()
        } else {
        requestClose()
    }
    fun requestClose(): Unit {
        trackCloseEvent()
        launch(this, Dispatchers.getMain(), null, PaywallInteractor$requestClose$1(this, null), 2, null)
    }
    fun trackCloseEvent(): Unit {
        launch(this, Dispatchers.getIO(), null, PaywallInteractor$trackCloseEvent$1(this, null), 2, null)
    }
    fun onScroll(): Unit {
        if (scrollEventTracked) {
        return
        scrollEventTracked = true
        mixpanelAnalytics.PAYWALL_SCROLL()
    }
    fun requestPriceAndDurationTextUpdate(offerDuration: OfferDuration): Unit {
        String format
        int days
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if ((currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null) == PaywallType.FREE_TRIAL) {
        val paywallServiceInput: PaywallServiceInput = paywallService
        val currentLanguage: String = localStorage.getCurrentLanguage()
        Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)")
        val priceFormatter: NumberFormat = paywallServiceInput.getPriceFormatter(currentLanguage)
        val i: Int = WhenMappings.$EnumSwitchMapping$1[offerDuration.ordinal()]
        if (i == 1) {
        format = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseWeeklyPrice()))
        } else if (i == 2) {
        format = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseMonthlyPrice()))
        } else if (i == 3) {
        format = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseThreeMonthPrice()))
        } else {
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        format = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseAnnualPrice()))
        val i2: Int = WhenMappings.$EnumSwitchMapping$1[offerDuration.ordinal()]
        if (i2 == 1) {
        days = currentPaywallInfo.getWeeklyFreeTrial().getDays()
        } else if (i2 == 2) {
        days = 0
        } else if (i2 == 3) {
        days = currentPaywallInfo.getThreeMonthFreeTrial().getDays()
        } else {
        if (i2 != 4) {
        throw NoWhenBranchMatchedException()
        days = currentPaywallInfo.getAnnualFreeTrial().getDays()
        val paywallPresenterInput: PaywallPresenterInput = presenter
        Intrinsics.checkNotNull(format)
        paywallPresenterInput.presentPriceAndDurationText(days, format, offerDuration)
        if (days > 0) {
        presenter.presentFreeTrialContinueButton(days, remoteConfigService.showLongSubscribeButtonText())
        } else {
        presenter.presentSubscribeButton()
    }
}
