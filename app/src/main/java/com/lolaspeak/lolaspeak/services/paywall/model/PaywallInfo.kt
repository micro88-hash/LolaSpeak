package com.lolaspeak.lolaspeak.services.paywall.model

import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo
import com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData

class PaywallInfo(
    offer: PersonalOffersData,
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
    // Without store products (none exist offline) no paywall can be offered.
    val paywallType: PaywallType = PaywallType.NONE

    val currentDiscount: Int
        get() = when (paywallType) {
            PaywallType.FREE_TRIAL -> 0
            PaywallType.SPECIAL_OFFER -> discounts.specialOfferDiscount
            PaywallType.BEST_OFFER -> discounts.bestOfferDiscount
            PaywallType.WINBACK_OFFER -> discounts.winbackOfferDiscount
            PaywallType.NONE -> 0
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
