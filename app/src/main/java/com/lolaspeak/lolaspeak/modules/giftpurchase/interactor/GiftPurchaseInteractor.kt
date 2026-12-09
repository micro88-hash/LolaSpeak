package com.lolaspeak.lolaspeak.modules.giftpurchase.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworkingInput
import com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import com.revenuecat.purchases.Package
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GiftPurchaseInteractor(
    private val presenter: GiftPurchasePresenterInput,
    private val networking: GiftPurchaseNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val source: Source
) : GiftPurchaseInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var offerDuration = OfferDuration.ANNUAL
    private var purchasedDuration = 0
    private var generatedGiftCode = ""
    private var isPurchasing = AtomicBoolean(false)
    private val analyticsName = "GIFT"

    override fun initialize() {
        mixpanelAnalytics.PAYWALL_VIEW(source, analyticsName, "")
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo != null) {
            val giftAnnualPrice = currentPaywallInfo.prices.giftAnnualPrice
            val giftThreeMonthPrice = currentPaywallInfo.prices.giftThreeMonthPrice
            val giftPromo = currentPaywallInfo.giftPromoList.firstOrNull()
            if (giftPromo != null) {
                localStorage.setGiftPromoViewed(user.id, giftPromo.id, true)
            }
            val priceFormatter = paywallService.getPriceFormatter(localStorage.currentLanguage)
            presenter.presentPriceData(
                priceFormatter.format(giftAnnualPrice),
                priceFormatter.format(giftThreeMonthPrice)
            )
            return
        }
        close()
    }

    override fun requestToClose() {
        if (source == Source.GIFT_BADGE) {
            presenter.presentCloseAlert()
        } else {
            close()
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun requestOfferByDuration(offerDuration: OfferDuration) {
        if (isPurchasing.get()) {
            return
        }
        if (this.offerDuration == offerDuration) {
            presenter.presentRepeatTap()
        } else {
            this.offerDuration = offerDuration
            presenter.presentOptionsAnimation(offerDuration)
        }
    }

    override fun requestPayment(activity: Activity) {
        if (isPurchasing.get()) {
            return
        }
        val totalMonths: Int? = when (offerDuration) {
            OfferDuration.THREE_MONTH -> 3
            OfferDuration.ANNUAL -> 12
            else -> null
        }
        val productPackage: Package? = when (offerDuration) {
            OfferDuration.THREE_MONTH ->
                paywallService.getCurrentPaywallInfo()?.products?.giftThreeMonthPackage
            OfferDuration.ANNUAL ->
                paywallService.getCurrentPaywallInfo()?.products?.giftAnnualPackage
            else -> null
        }
        if (productPackage != null && totalMonths != null) {
            isPurchasing.set(true)
            presenter.presentContinueButtonState(true)
            launch(Dispatchers.IO) {
                val purchaseResult = paywallService.purchaseConsumable(activity, productPackage)
                val orderId = purchaseResult.orderId
                if (purchaseResult.success && !orderId.isNullOrEmpty()) {
                    val promoId =
                        paywallService.getCurrentPaywallInfo()?.giftPromoList?.firstOrNull()?.id
                    val giftCodeResponse = networking.generateGiftCode(
                        orderId,
                        GiftCodeGenerationParams(totalMonths, promoId)
                    )
                    if (giftCodeResponse != null && giftCodeResponse.code.isNotEmpty()) {
                        purchasedDuration = totalMonths
                        generatedGiftCode = giftCodeResponse.code
                        withContext(Dispatchers.Main) {
                            presenter.presentPurchaseCompleted(purchasedDuration, generatedGiftCode)
                        }
                    }
                    mixpanelAnalytics.PAYWALL_PURCHASE_COMPLETED(
                        source,
                        analyticsName,
                        offerDuration.name
                    )
                }
                withContext(Dispatchers.Main) {
                    presenter.presentContinueButtonState(false)
                }
                isPurchasing.set(false)
            }
        }
    }

    override fun requestActivationCodeCopy() {
        presenter.presentActivationCodeCopy(generatedGiftCode)
    }

    override fun requestActivationCodeShare() {
        presenter.presentActivationCodeShare(purchasedDuration, generatedGiftCode)
    }
}
