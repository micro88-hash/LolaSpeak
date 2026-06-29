package com.lolaspeak.lolaspeak.modules.achievementlist.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
interface AchievementListInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun openAchievement(item: AchievementItem): Unit
}
