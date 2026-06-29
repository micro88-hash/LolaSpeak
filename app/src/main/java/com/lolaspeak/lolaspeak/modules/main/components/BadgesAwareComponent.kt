package com.lolaspeak.lolaspeak.modules.main.components

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
interface BadgesAwareComponent {

    fun hideGiftBadge(): Unit
    fun hidePaywallBadge(): Unit
    fun showGiftBadge(image: String, text: String): Unit
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit
    fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean): Unit
}
