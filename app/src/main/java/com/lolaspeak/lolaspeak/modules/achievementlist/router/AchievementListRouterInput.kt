package com.lolaspeak.lolaspeak.modules.achievementlist.router

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

interface AchievementListRouterInput {

    fun close(): Unit
    fun openCourse(courseId: Int): Unit
    fun openAchievement(item: AchievementItem): Unit
}
