package com.lolaspeak.lolaspeak.services.paywall.model

import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo
import com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData
import com.revenuecat.purchases.Package

class PaywallInfo(
    offer: PersonalOffersData,
    val products: ProductPackageData,
    val weeklyFreeTrial: FreeTrialData,
    val threeMonthFreeTrial: FreeTrialData,
    val annualFreeTrial: FreeTrialData,
    val prices: PriceData,
    private val discounts: DiscountData,
    val giftPromoList: List<GiftPromo>
) {
    val offerExpiresMillis: Long = (offer.expirationAt ?: 0L) * 1000
    val isSubscribed: Boolean = offer.isSubscribed
    val subscriptionSource: SubscriptionSource = SubscriptionSource.parse(offer.subscriptionSource)
    val paywallType: PaywallType = if (isSubscribed) {
        PaywallType.NONE
    } else if (products.isNotEmpty()) {
        when (offer.state) {
            "WINBACK" -> PaywallType.WINBACK_OFFER
            "OFFER_50" -> PaywallType.BEST_OFFER
            "OFFER_30" -> PaywallType.SPECIAL_OFFER
            else -> PaywallType.FREE_TRIAL
        }
    } else {
        PaywallType.NONE
    }

    val currentDiscount: Int
        get() = when (paywallType) {
            PaywallType.FREE_TRIAL -> 0
            PaywallType.SPECIAL_OFFER -> discounts.specialOfferDiscount
            PaywallType.BEST_OFFER -> discounts.bestOfferDiscount
            PaywallType.WINBACK_OFFER -> discounts.winbackOfferDiscount
            PaywallType.NONE -> 0
        }

    data class ProductPackageData(
        val baseWeeklyPackage: Package? = null,
        val baseMonthlyPackage: Package? = null,
        val baseThreeMonthPackage: Package? = null,
        val baseAnnualPackage: Package? = null,
        val specialOfferPackage: Package? = null,
        val bestOfferPackage: Package? = null,
        val winbackOfferPackage: Package? = null,
        val giftAnnualPackage: Package? = null,
        val giftThreeMonthPackage: Package? = null
    ) {
        fun isNotEmpty(): Boolean {
            return baseWeeklyPackage != null &&
                baseMonthlyPackage != null &&
                baseThreeMonthPackage != null &&
                baseAnnualPackage != null &&
                specialOfferPackage != null &&
                bestOfferPackage != null &&
                winbackOfferPackage != null
        }
    }

    data class FreeTrialData(
        val isAvailable: Boolean,
        val days: Int
    )

    data class PriceData(
        val baseWeeklyPrice: Float,
        val baseMonthlyPrice: Float,
        val baseThreeMonthPrice: Float,
        val baseAnnualPrice: Float,
        val specialOfferPrice: Float,
        val bestOfferPrice: Float,
        val winbackOfferPrice: Float,
        val giftAnnualPrice: Float,
        val giftThreeMonthPrice: Float,
        val currencyCode: String
    )

    data class DiscountData(
        val specialOfferDiscount: Int,
        val bestOfferDiscount: Int,
        val winbackOfferDiscount: Int
    )
}
