package com.lolaspeak.lolaspeak.services.paywall.model

import com.appsflyer.AppsFlyerProperties
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo
import com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData
import com.revenuecat.purchases.Package
import java.util.List
import kotlin.NoWhenBranchMatchedException
data class PaywallInfo(
    val annualFreeTrial: FreeTrialData,
    val discounts: DiscountData,
    val giftPromoList: List<GiftPromo>,
    val isSubscribed: Boolean,
    val offerExpiresMillis: Long,
    val paywallType: PaywallType,
    val prices: PriceData,
    val products: ProductPackageData,
    val subscriptionSource: SubscriptionSource,
    val threeMonthFreeTrial: FreeTrialData,
    val weeklyFreeTrial: FreeTrialData,
    val baseAnnualPackage: Package,
    val baseMonthlyPackage: Package,
    val baseThreeMonthPackage: Package,
    val baseWeeklyPackage: Package,
    val bestOfferPackage: Package,
    val giftAnnualPackage: Package,
    val giftThreeMonthPackage: Package,
    val specialOfferPackage: Package,
    val winbackOfferPackage: Package,
    val days: Int,
    val isAvailable: Boolean,
    val baseAnnualPrice: Float,
    val baseMonthlyPrice: Float,
    val baseThreeMonthPrice: Float,
    val baseWeeklyPrice: Float,
    val bestOfferPrice: Float,
    val currencyCode: String,
    val giftAnnualPrice: Float,
    val giftThreeMonthPrice: Float,
    val specialOfferPrice: Float,
    val winbackOfferPrice: Float,
    val bestOfferDiscount: Int,
    val specialOfferDiscount: Int,
    val winbackOfferDiscount: Int
)
