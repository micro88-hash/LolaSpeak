package com.lolaspeak.lolaspeak.modules.recent.model

import androidx.media3.exoplayer.analytics.AnalyticsListener
import com.facebook.appevents.iap.InAppPurchaseConstants
data class RecentActivityItem(
    val available: Boolean,
    val dateGroup: RecentPeriodKind,
    val id: Int,
    val isDateItem: Boolean,
    val kind: RecentActivityKind
)
