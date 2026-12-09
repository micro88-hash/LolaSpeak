package com.lolaspeak.lolaspeak.modules.achievementlist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

interface AchievementListPresenterInput {

    fun close(): Unit
    fun presentAchievements(items: List<AchievementItem>): Unit
    fun presentCourse(courseId: Int): Unit
    fun presentAchievement(item: AchievementItem): Unit
}
