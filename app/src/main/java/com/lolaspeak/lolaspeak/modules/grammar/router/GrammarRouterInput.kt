package com.lolaspeak.lolaspeak.modules.grammar.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface GrammarRouterInput {

    fun openAchievement(achievementItem: AchievementItem): Unit
    fun openFeedbackModal(): Unit
    fun openGiftPurchaseScreen(): Unit
    fun openGrammarSpeaking(launcher: ActivityResultLauncher<Intent>, id: Int, programId: Int): Unit
    fun openGrammarTheory(launcher: ActivityResultLauncher<Intent>, id: Int, programId: Int, exerciseSource: GrammarExerciseSource): Unit
    fun openGrammarTopic(launcher: ActivityResultLauncher<Intent>, id: Int, programId: Int): Unit
    fun openLeaderboardResult(leaderboardResult: LeaderboardResultData): Unit
    fun openPaywall(source: Source): Unit
    fun openProfile(): Unit
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit
}
