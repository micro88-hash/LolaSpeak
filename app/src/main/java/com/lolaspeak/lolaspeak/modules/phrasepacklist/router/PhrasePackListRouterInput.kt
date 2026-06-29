package com.lolaspeak.lolaspeak.modules.phrasepacklist.router

import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
interface PhrasePackListRouterInput {

    fun close(): Unit
    fun openAchievement(achievement: AchievementItem): Unit
    fun openContentFilterPicker(launcher: ActivityResultLauncher<ContentFilterRequest>, request: ContentFilterRequest): Unit
    fun openPaywall(): Unit
    fun openPhrasePack(packId: Int): Unit
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun openWinbackOffer(): Unit
}
