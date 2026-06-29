package com.lolaspeak.lolaspeak.modules.achievement.router



interface AchievementRouterInput {

    fun close(): Unit
    fun openShareAchievement(shareImage: String): Unit
}
