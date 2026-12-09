package com.lolaspeak.lolaspeak.modules.achievement.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind

interface AchievementPresenterInput {

    fun close(): Unit
    fun presentTitle(isNewAchievement: Boolean): Unit
    fun presentLogo(image: String): Unit
    fun presentKind(kind: AchievementKind): Unit
    fun presentLevel(level: Int): Unit
    fun presentResult(kind: AchievementKind, totalAmount: Int): Unit
    fun shareAchievement(shareImage: String): Unit
    fun presentCourseLogo(image: String): Unit
    fun presentResult(resId: Int): Unit
    fun presentLogo(resId: Int): Unit
}
