package com.lolaspeak.lolaspeak.extensions

import com.revenuecat.purchases.models.Period
import kotlin.NoWhenBranchMatchedException
fun getDays(period: Period) {
    val value: Int = period.getValue()
    val i: Int = WhenMappings.$EnumSwitchMapping$0[period.getUnit().ordinal()]
    val i2: Int = 1
    if (i != 1) {
    if (i == 2) {
    i2 = 7
    } else if (i == 3) {
    i2 = 30
    } else if (i == 4) {
    i2 = 365
    } else {
    if (i != 5) {
    throw NoWhenBranchMatchedException()
    i2 = 0
    return value * i2
}
