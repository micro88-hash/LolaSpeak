package com.lolaspeak.lolaspeak.modules.achievement.model

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class AchievementItem(
    val courseId: Int,
    val kind: AchievementKind,
    val level: Int,
    val state: AchievementState,
    val totalAmount: Int
)
