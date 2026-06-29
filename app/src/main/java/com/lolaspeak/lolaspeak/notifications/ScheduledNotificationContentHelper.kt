package com.lolaspeak.lolaspeak.notifications

import android.content.Context
import android.content.res.Configuration
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.DateExtKt
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.Arrays
import java.util.Date
import java.util.Locale
import kotlin.collections.ArraysKt
import kotlin.jvm.internal.StringCompanionObject
import kotlin.random.Random
import kotlin.ranges.IntRange
import kotlin.ranges.RangesKt
data class ScheduledNotificationContentHelper(
    val text: String,
    val title: String
)
