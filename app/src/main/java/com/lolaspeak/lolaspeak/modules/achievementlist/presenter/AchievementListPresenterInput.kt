package com.lolaspeak.lolaspeak.modules.achievementlist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import java.util.List
interface AchievementListPresenterInput {

    fun close(): Unit
    fun presentAchievement(item: AchievementItem): Unit
    fun presentAchievements(items: List<AchievementItem>): Unit
    fun presentCourse(courseId: Int): Unit
}
