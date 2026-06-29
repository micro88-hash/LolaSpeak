package com.lolaspeak.lolaspeak.modules.unitcompleted.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import java.util.List
import kotlin.collections.CollectionsKt
data class UnitCompletedPage(
    val awardsInProgress: List<AchievementItem>,
    val earnedAward: AchievementItem,
    val leaderboardData: LeaderboardData,
    val sectionData: SectionData,
    val type: UnitCompletedPageType,
    val unitData: UnitData
)
