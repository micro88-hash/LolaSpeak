package com.lolaspeak.lolaspeak.modules.grammar.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface GrammarRouterInput {

    fun openStreakDayCompleted(streakProgress: StreakProgress)
    fun openAchievement(achievementItem: AchievementItem)
    fun openLeaderboardResult(leaderboardResult: LeaderboardResultData)
    fun openProfile()
    fun openPaywall(source: Source)
    fun openGrammarTheory(
        launcher: ActivityResultLauncher<Intent>,
        id: Int,
        programId: Int,
        exerciseSource: GrammarExerciseSource
    )
    fun openGrammarTopic(launcher: ActivityResultLauncher<Intent>, id: Int, programId: Int)
    fun openGrammarSpeaking(launcher: ActivityResultLauncher<Intent>, id: Int, programId: Int)
    fun openFeedbackModal()
    fun openGiftPurchaseScreen()
}
