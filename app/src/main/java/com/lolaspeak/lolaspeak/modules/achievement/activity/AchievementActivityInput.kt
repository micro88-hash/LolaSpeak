package com.lolaspeak.lolaspeak.modules.achievement.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind

interface AchievementActivityInput {

    fun close(): Unit
    fun displayTitle(isNewAchievement: Boolean): Unit
    fun displayLogo(image: String): Unit
    fun displayKind(kind: AchievementKind): Unit
    fun displayLevel(level: Int): Unit
    fun displayResult(kind: AchievementKind, totalAmount: Int): Unit
    fun shareAchievement(shareImage: String): Unit
    fun displayCourseLogo(image: String): Unit
    fun displayResult(resId: Int): Unit
    fun displayLogo(resId: Int): Unit
}
