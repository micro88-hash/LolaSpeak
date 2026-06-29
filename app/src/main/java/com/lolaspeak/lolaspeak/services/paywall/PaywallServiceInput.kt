package com.lolaspeak.lolaspeak.services.paywall

import android.app.Activity
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult
import com.revenuecat.purchases.Package
import java.text.NumberFormat
import kotlin.Unit
import kotlin.coroutines.Continuation
interface PaywallServiceInput {

    val countryCode: String
    suspend fun cancelPersonalOffer(): Any
    suspend fun fetchCurrentPaywallInfo(): Any
    fun getPriceFormatter(currentLanguage: String): NumberFormat
    suspend fun getSubscriptionData(): Any
    suspend fun notifyWasSubscribed(): Any
    suspend fun purchaseConsumable(activity: Activity, r2: Package): Any
    suspend fun purchaseSubscription(activity: Activity, r2: Package, z: Boolean, str: String): Any
    suspend fun startWinbackTimer(): Any
}
