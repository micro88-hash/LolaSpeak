package com.lolaspeak.lolaspeak.modules.achievement.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class AchievementItem(
    val courseId: Int,
    val kind: AchievementKind,
    val level: Int,
    val state: AchievementState,
    val totalAmount: Int
) : Parcelable
