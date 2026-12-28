package com.lolaspeak.lolaspeak.modules.unitcompleted.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

interface UnitCompletedInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun onPageSelected(position: Int): Unit
    fun shareAchievement(item: AchievementItem): Unit
    fun shareUnitCompleted(imageUrl: String): Unit
}
