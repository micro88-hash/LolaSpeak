package com.lolaspeak.lolaspeak.modules.speak.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface SpeakRouterInput {
    fun openCourse(id: Int)
    fun openPaywall(source: Source)
    fun openPhrasePack(packId: Int, isAiContent: Boolean)
    fun openAchievement(achievement: AchievementItem)
    fun openStreakDayCompleted(streakProgress: StreakProgress)
    fun openProfile()
    fun openCourseList()
    fun openPhrasePackList()
    fun openFreeSpeakingList()
    fun openReadingChats()
    fun openChatPractice(
        chatId: Int,
        chatDifficulty: String,
        isFreeSpeaking: Boolean,
        isUserGenerated: Boolean
    )
    fun openLeaderboardResult(data: LeaderboardResultData)
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>)
    fun openStudyBuddy()
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, aiContentId: Int)
    fun openWordsPractice(selectedWords: List<Int>)
    fun openGrammarExercise(launcher: ActivityResultLauncher<Intent>, aiContentId: Int)
    fun openGrammarSpeaking(aiContentId: Int)
    fun openSearchHistory(searchText: String = "", selectedTab: Int = -1)
    fun openGiftPurchaseScreen()
}
