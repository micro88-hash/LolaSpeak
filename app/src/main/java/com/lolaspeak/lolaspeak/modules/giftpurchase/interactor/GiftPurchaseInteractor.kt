package com.lolaspeak.lolaspeak.modules.giftpurchase.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworkingInput
import com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import com.revenuecat.purchases.Package
import io.sentry.SentryBaseEvent
import java.text.NumberFormat
import java.util.List
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class GiftPurchaseInteractor : GiftPurchaseInteractorInput, CoroutineScope {
    private var k: ,
    private val analyticsName: String
    private var generatedGiftCode: String
    private var isPurchasing: AtomicBoolean
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: GiftPurchaseNetworkingInput
    private var offerDuration: OfferDuration
    private val paywallService: PaywallServiceInput
    private val presenter: GiftPurchasePresenterInput
    private var purchasedDuration: Int
    private val source: Source
    private val user: UserInput
    private var mv: 3,
    private var iArr: Array<Int>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun GiftPurchaseInteractor(presenter: GiftPurchasePresenterInput, networking: GiftPurchaseNetworkingInput, paywallService: PaywallServiceInput, localStorage: LocalStorageInput, mixpanelAnalytics: MixpanelAnalyticsInput, source: Source): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        paywallService = paywallService
        localStorage = localStorage
        mixpanelAnalytics = mixpanelAnalytics
        source = source
        user = User()
        offerDuration = OfferDuration.ANNUAL
        generatedGiftCode = ""
        isPurchasing = AtomicBoolean(false)
        analyticsName = "GIFT"
    }
    fun initialize(): Unit {
        mixpanelAnalytics.PAYWALL_VIEW(source, analyticsName, "")
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo != null) {
        val giftAnnualPrice: Float = currentPaywallInfo.getPrices().getGiftAnnualPrice()
        val giftThreeMonthPrice: Float = currentPaywallInfo.getPrices().getGiftThreeMonthPrice()
        val giftPromo: GiftPromo = (GiftPromo) firstOrNull((List) currentPaywallInfo.getGiftPromoList())
        if (giftPromo != null) {
        localStorage.setGiftPromoViewed(user.getId(), giftPromo.getId(), true)
        val paywallServiceInput: PaywallServiceInput = paywallService
        val currentLanguage: String = localStorage.getCurrentLanguage()
        Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)")
        val priceFormatter: NumberFormat = paywallServiceInput.getPriceFormatter(currentLanguage)
        val format: String = priceFormatter.format(Float.valueOf(giftAnnualPrice))
        val format2: String = priceFormatter.format(Float.valueOf(giftThreeMonthPrice))
        val giftPurchasePresenterInput: GiftPurchasePresenterInput = presenter
        Intrinsics.checkNotNull(format)
        Intrinsics.checkNotNull(format2)
        giftPurchasePresenterInput.presentPriceData(format, format2)
        return
        close()
    }
    fun requestToClose(): Unit {
        if (source == Source.GIFT_BADGE) {
        presenter.presentCloseAlert()
        } else {
        close()
    }
    fun close(): Unit {
        presenter.close()
    }
    fun requestOfferByDuration(offerDuration: OfferDuration): Unit {
        if (isPurchasing.get()) {
        return
        if (offerDuration == offerDuration) {
        presenter.presentRepeatTap()
        } else {
        offerDuration = offerDuration
        presenter.presentOptionsAnimation(offerDuration)
    }
    fun requestPayment(activity: Activity): Unit {
        Integer num
        PaywallInfo.ProductPackageData products
        PaywallInfo currentPaywallInfo
        PaywallInfo.ProductPackageData products2
        if (isPurchasing.get()) {
        return
        val i: Int = WhenMappings.$EnumSwitchMapping$0[offerDuration.ordinal()]
        val r4: Package = null
        if (i == 1) {
        num = 3
        } else {
        num = i != 2 ? null : 12
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[offerDuration.ordinal()]
        if (i2 == 1) {
        val currentPaywallInfo2: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo2 != null && (products = currentPaywallInfo2.getProducts()) != null) {
        r4 = products.getGiftThreeMonthPackage()
        } else if (i2 == 2 && (currentPaywallInfo = paywallService.getCurrentPaywallInfo()) != null && (products2 = currentPaywallInfo.getProducts()) != null) {
        r4 = products2.getGiftAnnualPackage()
        val r3: Package = r4
        if (r3 == null || num == null) {
        return
        isPurchasing.set(true)
        presenter.presentContinueButtonState(true)
        launch(this, Dispatchers.getIO(), null, GiftPurchaseInteractor$requestPayment$1(this, activity, r3, num, null), 2, null)
    }
    fun requestActivationCodeCopy(): Unit {
        presenter.presentActivationCodeCopy(generatedGiftCode)
    }
    fun requestActivationCodeShare(): Unit {
        presenter.presentActivationCodeShare(purchasedDuration, generatedGiftCode)
    }
}
