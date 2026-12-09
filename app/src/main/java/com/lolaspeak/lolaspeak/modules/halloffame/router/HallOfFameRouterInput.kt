package com.lolaspeak.lolaspeak.modules.halloffame.router

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

interface HallOfFameRouterInput {
    fun close()
    fun openAchievementsList(achievementsList: List<Parcelable>)
    fun openAchievement(item: AchievementItem, isNew: Boolean)
    fun openCourse(id: Int)
}
