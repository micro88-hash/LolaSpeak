package com.lolaspeak.lolaspeak.modules.main.components

import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType

interface BadgesAwareComponent {
    fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    )
    fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean)
    fun hidePaywallBadge()
    fun showGiftBadge(image: String, text: String)
    fun hideGiftBadge()
}
