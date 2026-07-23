package com.lolaspeak.lolaspeak.services.paywall.model

data class ConsumablePurchaseResult(
    val success: Boolean,
    val orderId: String?,
    val userCancelled: Boolean
)
