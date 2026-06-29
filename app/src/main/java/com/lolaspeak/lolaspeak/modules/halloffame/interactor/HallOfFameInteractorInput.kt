package com.lolaspeak.lolaspeak.modules.halloffame.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
interface HallOfFameInteractorInput {

    fun close(): Unit
    fun onResume(): Unit
    fun openAchievement(item: AchievementItem): Unit
    fun openAchievementList(kind: AchievementKind): Unit
}
