package com.lolaspeak.lolaspeak.modules.achievementlist.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

interface AchievementListActivityInput {

    fun close(): Unit
    fun displayAchievements(items: List<AchievementItem>): Unit
    fun displayCourse(courseId: Int): Unit
    fun displayAchievement(item: AchievementItem): Unit
}
