package com.lolaspeak.lolaspeak.services.paywall

import android.app.Activity
import com.lolaspeak.lolaspeak.extensions.days
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource
import com.revenuecat.purchases.Package
import com.revenuecat.purchases.PackageType
import com.revenuecat.purchases.PurchaseParams
import com.revenuecat.purchases.Purchases
import com.revenuecat.purchases.PurchasesTransactionException
import com.revenuecat.purchases.awaitOfferings
import com.revenuecat.purchases.awaitPurchase
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale
import kotlin.math.roundToInt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class PaywallService(
    private val apiService: NetworkApiService,
) : PaywallServiceInput, CoroutineScope by MainScope() {

    override fun getCountryCode(): String =
        Purchases.sharedInstance.storefrontCountryCode ?: ""

    override fun getCurrentPaywallInfo(): PaywallInfo? = storedCurrentPaywallInfo

    override suspend fun fetchCurrentPaywallInfo() {
        coroutineScope {
            try {
                val currentOfferDeferred = async { getPersonalOffers() }
                val productsDeferred = async { getProductPackages() }
                val giftPromoListDeferred = async { getGiftPromoList() }
                val currentOffer = currentOfferDeferred.await() ?: return@coroutineScope
                val products = productsDeferred.await()
                val giftPromoList = giftPromoListDeferred.await()
                val prices = getPriceData(products)
                storedCurrentPaywallInfo = PaywallInfo(
                    offer = currentOffer,
                    products = products,
                    weeklyFreeTrial = getFreeTrialData(products.baseWeeklyPackage),
                    threeMonthFreeTrial = getFreeTrialData(products.baseThreeMonthPackage),
                    annualFreeTrial = getFreeTrialData(products.baseAnnualPackage),
                    prices = prices,
                    discounts = getDiscountData(prices),
                    giftPromoList = giftPromoList,
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private suspend fun getGiftPromoList() =
        try {
            apiService.getGiftPromoList().giftPromoList
        } catch (_: Exception) {
            emptyList()
        }

    private suspend fun getPersonalOffers() =
        try {
            apiService.getPersonalOffers()
        } catch (_: Exception) {
            null
        }

    private suspend fun getProductPackages(): PaywallInfo.ProductPackageData {
        return try {
            val offerings = Purchases.sharedInstance.awaitOfferings()
            val allPackages = offerings.all.values
                .flatMap { it.availablePackages }

            PaywallInfo.ProductPackageData(
                baseWeeklyPackage = getPackage(allPackages, FREE_TRIAL_OFFERING_TAG, PackageType.WEEKLY),
                baseMonthlyPackage = getPackage(allPackages, FREE_TRIAL_OFFERING_TAG, PackageType.MONTHLY),
                baseThreeMonthPackage = getPackage(allPackages, FREE_TRIAL_OFFERING_TAG, PackageType.THREE_MONTH),
                baseAnnualPackage = getPackage(allPackages, FREE_TRIAL_OFFERING_TAG, PackageType.ANNUAL),
                specialOfferPackage = getPackage(allPackages, SPECIAL_OFFERING_TAG, PackageType.ANNUAL),
                bestOfferPackage = getPackage(allPackages, BEST_OFFERING_TAG, PackageType.ANNUAL),
                winbackOfferPackage = getPackage(allPackages, WINBACK_OFFER_TAG, PackageType.THREE_MONTH),
                giftAnnualPackage = getPackage(allPackages, GIFT_OFFERING_TAG, PackageType.ANNUAL),
                giftThreeMonthPackage = getPackage(allPackages, GIFT_OFFERING_TAG, PackageType.THREE_MONTH),
            )
        } catch (_: Exception) {
            PaywallInfo.ProductPackageData()
        }
    }

    private fun getPackage(
        packages: List<Package>,
        offeringIdentifier: String,
        packageType: PackageType,
    ): Package? {
        return packages
            .filter { it.presentedOfferingContext.offeringIdentifier == offeringIdentifier }
            .firstOrNull { it.packageType == packageType }
    }

    private fun getFreeTrialData(productPackage: Package?): PaywallInfo.FreeTrialData {
        if (productPackage == null) {
            return PaywallInfo.FreeTrialData(isAvailable = false, days = 0)
        }
        val currencyCode = productPackage.product.price.currencyCode
        val freeTrial = productPackage.product.subscriptionOptions?.freeTrial
        if (freeTrial == null || currencyCode == "INR") {
            return PaywallInfo.FreeTrialData(isAvailable = false, days = 0)
        }
        val days = freeTrial.freePhase?.billingPeriod?.days ?: 0
        return PaywallInfo.FreeTrialData(isAvailable = days > 0, days = days)
    }

    private fun getPriceData(products: PaywallInfo.ProductPackageData): PaywallInfo.PriceData {
        val currencyCode = products.baseAnnualPackage?.product?.price?.currencyCode.orEmpty()
        return PaywallInfo.PriceData(
            baseWeeklyPrice = getPrice(products.baseWeeklyPackage),
            baseMonthlyPrice = getPrice(products.baseMonthlyPackage),
            baseThreeMonthPrice = getPrice(products.baseThreeMonthPackage),
            baseAnnualPrice = getPrice(products.baseAnnualPackage),
            specialOfferPrice = getPrice(products.specialOfferPackage),
            bestOfferPrice = getPrice(products.bestOfferPackage),
            winbackOfferPrice = getPrice(products.winbackOfferPackage),
            giftAnnualPrice = getPrice(products.giftAnnualPackage),
            giftThreeMonthPrice = getPrice(products.giftThreeMonthPackage),
            currencyCode = currencyCode,
        )
    }

    private fun getPrice(productPackage: Package?): Float {
        return (productPackage?.product?.price?.amountMicros ?: 0L) / 1_000_000.0f
    }

    private fun getDiscountData(priceData: PaywallInfo.PriceData): PaywallInfo.DiscountData {
        return PaywallInfo.DiscountData(
            specialOfferDiscount = if (priceData.baseAnnualPrice == 0.0f) {
                0
            } else {
                roundDiscount((1 - priceData.specialOfferPrice / priceData.baseAnnualPrice) * 100)
            },
            bestOfferDiscount = if (priceData.baseAnnualPrice == 0.0f) {
                0
            } else {
                roundDiscount((1 - priceData.bestOfferPrice / priceData.baseAnnualPrice) * 100)
            },
            winbackOfferDiscount = if (priceData.baseMonthlyPrice == 0.0f) {
                0
            } else {
                roundDiscount((1 - (priceData.winbackOfferPrice / priceData.baseMonthlyPrice) / 3.0f) * 100)
            },
        )
    }

    private fun roundDiscount(discount: Float): Int {
        return when {
            discount >= 30.0f -> (discount.roundToInt() / 5) * 5
            discount >= 27.0f -> 27
            discount >= 25.0f -> 25
            discount >= 22.0f -> 22
            discount >= 20.0f -> 20
            discount >= 17.0f -> 17
            discount >= 15.0f -> 15
            discount >= 12.0f -> 12
            discount >= 10.0f -> 10
            discount >= 7.0f -> 7
            else -> 5
        }
    }

    override suspend fun cancelPersonalOffer() {
        try {
            apiService.cancelPersonalOffer()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun startWinbackTimer() {
        try {
            apiService.startWinbackTimer()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun getSubscriptionData(): SubscriptionData {
        return try {
            val data = apiService.isSubscribed()
            //SubscriptionData(data.isSubscribed, SubscriptionSource.parse(data.subscriptionSource))
            // TODO: make subscribed flag manually
            SubscriptionData(true, SubscriptionSource.STRIPE)
        } catch (_: Exception) {
            SubscriptionData()
        }
    }

    override suspend fun notifyWasSubscribed(): Boolean {
        return try {
            apiService.notifyWasSubscribed().isSubscribed
        } catch (_: Exception) {
            false
        }
    }

    override suspend fun purchaseSubscription(
        activity: Activity,
        aPackage: Package,
        notificationRequired: Boolean,
        paywallSessionId: String,
    ): SubscriptionPurchaseResult {
        return try {
            Purchases.sharedInstance.setAttributes(
                mapOf(
                    "notification_required" to if (notificationRequired) "1" else "0",
                    "paywall_session_id" to paywallSessionId,
                ),
            )
            val purchaseResult = Purchases.sharedInstance.awaitPurchase(
                PurchaseParams.Builder(activity, aPackage).build(),
            )
            val hasActiveEntitlement = purchaseResult.customerInfo.entitlements.active.isNotEmpty()
            SubscriptionPurchaseResult(success = hasActiveEntitlement, userCancelled = false)
        } catch (e: PurchasesTransactionException) {
            SubscriptionPurchaseResult(success = false, userCancelled = e.userCancelled)
        } catch (_: Exception) {
            SubscriptionPurchaseResult(success = false, userCancelled = false)
        }
    }

    override suspend fun purchaseConsumable(
        activity: Activity,
        aPackage: Package,
    ): ConsumablePurchaseResult {
        return try {
            val purchaseResult = Purchases.sharedInstance.awaitPurchase(
                PurchaseParams.Builder(activity, aPackage).build(),
            )
            val orderId = purchaseResult.storeTransaction.orderId
            val success = !orderId.isNullOrEmpty()
            ConsumablePurchaseResult(
                orderId = orderId.orEmpty(),
                success = success,
                userCancelled = false,
            )
        } catch (e: PurchasesTransactionException) {
            ConsumablePurchaseResult(orderId = "", success = false, userCancelled = e.userCancelled)
        } catch (_: Exception) {
            ConsumablePurchaseResult(orderId = "", success = false, userCancelled = false)
        }
    }

    override fun getPriceFormatter(currentLanguage: String): NumberFormat {
        val formatter = if (currentLanguage == "ar") {
            NumberFormat.getCurrencyInstance(Locale(UserLanguageHelper.ENG_LANG_CODE))
        } else {
            NumberFormat.getCurrencyInstance()
        }
        formatter.minimumFractionDigits = 2
        formatter.maximumFractionDigits = 2
        try {
            getCurrentPaywallInfo()?.prices?.currencyCode?.let { code ->
                formatter.currency = Currency.getInstance(code)
            }
        } catch (_: Exception) {
        }
        return formatter
    }

    private companion object {
        private const val FREE_TRIAL_OFFERING_TAG = "android-20-dec-2023"
        private const val SPECIAL_OFFERING_TAG = "android-25-dec-2023-special"
        private const val BEST_OFFERING_TAG = "android-28-mar-2024-best"
        private const val WINBACK_OFFER_TAG = "winback_offer"
        private const val GIFT_OFFERING_TAG = "gift_offering_feb_2025"

        private var storedCurrentPaywallInfo: PaywallInfo? = null
    }
}
