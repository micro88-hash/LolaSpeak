package com.lolaspeak.lolaspeak.services.paywall

import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import java.text.NumberFormat

interface PaywallServiceInput {
    fun getCurrentPaywallInfo(): PaywallInfo?
    fun getCountryCode(): String

    suspend fun fetchCurrentPaywallInfo()
    suspend fun cancelPersonalOffer()
    suspend fun startWinbackTimer()
    suspend fun getSubscriptionData(): SubscriptionData
    suspend fun notifyWasSubscribed(): Boolean
    fun getPriceFormatter(currentLanguage: String): NumberFormat
}
