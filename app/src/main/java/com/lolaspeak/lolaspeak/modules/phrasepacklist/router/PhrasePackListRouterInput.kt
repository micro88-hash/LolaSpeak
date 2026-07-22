package com.lolaspeak.lolaspeak.modules.phrasepacklist.router

import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

interface PhrasePackListRouterInput {
    fun close()
    fun openPhrasePack(packId: Int)
    fun openAchievement(achievement: AchievementItem)
    fun openStreakDayCompleted(streakProgress: StreakProgress)
    fun openPaywall()
    fun openWinbackOffer()
    fun openContentFilterPicker(
        launcher: ActivityResultLauncher<ContentFilterRequest>,
        request: ContentFilterRequest
    )
}
