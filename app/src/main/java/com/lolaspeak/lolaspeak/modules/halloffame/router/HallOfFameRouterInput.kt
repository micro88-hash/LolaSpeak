package com.lolaspeak.lolaspeak.modules.halloffame.router

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import java.util.List
interface HallOfFameRouterInput {

    fun close(): Unit
    fun openAchievement(item: AchievementItem, isNew: Boolean): Unit
    fun openAchievementsList(achievementsList: List<Parcelable>): Unit
    fun openCourse(id: Int): Unit
}
