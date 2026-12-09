package com.lolaspeak.lolaspeak.modules.halloffame.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind

interface HallOfFameInteractorInput {
    fun onResume()
    fun close()
    fun openAchievement(item: AchievementItem)
    fun openAchievementList(kind: AchievementKind)
}
