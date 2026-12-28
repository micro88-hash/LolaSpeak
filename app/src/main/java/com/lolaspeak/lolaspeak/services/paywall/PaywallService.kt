package com.lolaspeak.lolaspeak.services.paywall

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

class PaywallService(
    private val apiService: BackendService
) : PaywallServiceInput {

    // No store product query offline, so there is never a paywall to describe.
    override fun getCurrentPaywallInfo(): PaywallInfo? = null

    override fun getCountryCode(): String = Locale.getDefault().country

    override suspend fun fetchCurrentPaywallInfo() {
        // Offline app: there is no store, no personal offer and no paywall (the subscription is always active).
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

    override fun getPriceFormatter(currentLanguage: String): NumberFormat {
        val formatter = if (currentLanguage == "ar") {
            NumberFormat.getCurrencyInstance(Locale(UserLanguageHelper.ENG_LANG_CODE))
        } else {
            NumberFormat.getCurrencyInstance()
        }
        formatter.minimumFractionDigits = 2
        formatter.maximumFractionDigits = 2
        try {
            val info = getCurrentPaywallInfo()
            if (info != null) {
                formatter.currency = Currency.getInstance(info.prices.currencyCode)
            }
        } catch (_: Exception) {
        }
        return formatter
    }
}
