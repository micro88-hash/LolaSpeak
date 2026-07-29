package com.lolaspeak.lolaspeak.extensions

import com.revenuecat.purchases.models.Period

val Period.days: Int
    get() {
        val multiplier = when (unit) {
            Period.Unit.DAY -> 1
            Period.Unit.WEEK -> 7
            Period.Unit.MONTH -> 30
            Period.Unit.YEAR -> 365
            Period.Unit.UNKNOWN -> 0
        }
        return value * multiplier
    }