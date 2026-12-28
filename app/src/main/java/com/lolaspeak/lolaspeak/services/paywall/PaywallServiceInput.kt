package com.lolaspeak.lolaspeak.services.paywall

import android.app.Activity
import com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult
import com.revenuecat.purchases.Package
import java.text.NumberFormat

interface PaywallServiceInput {
    fun getCurrentPaywallInfo(): PaywallInfo?
    fun getCountryCode(): String

    suspend fun fetchCurrentPaywallInfo()
    suspend fun cancelPersonalOffer()
    suspend fun startWinbackTimer()
    suspend fun getSubscriptionData(): SubscriptionData
    suspend fun notifyWasSubscribed(): Boolean
    suspend fun purchaseSubscription(
        activity: Activity,
        aPackage: Package,
        notificationRequired: Boolean,
        paywallSessionId: String
    ): SubscriptionPurchaseResult
    suspend fun purchaseConsumable(
        activity: Activity,
        aPackage: Package
    ): ConsumablePurchaseResult
    fun getPriceFormatter(currentLanguage: String): NumberFormat
}
