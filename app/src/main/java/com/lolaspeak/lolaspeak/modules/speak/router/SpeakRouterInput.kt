package com.lolaspeak.lolaspeak.modules.speak.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
interface SpeakRouterInput {

    fun openAchievement(achievement: AchievementItem): Unit
    fun openChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean, isUserGenerated: Boolean): Unit
    fun openCourse(id: Int): Unit
    fun openCourseList(): Unit
    fun openFreeSpeakingList(): Unit
    fun openGiftPurchaseScreen(): Unit
    fun openGrammarExercise(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit
    fun openGrammarSpeaking(aiContentId: Int): Unit
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>): Unit
    fun openLeaderboardResult(data: LeaderboardResultData): Unit
    fun openPaywall(source: Source): Unit
    fun openPhrasePack(packId: Int, isAiContent: Boolean): Unit
    fun openPhrasePackList(): Unit
    fun openProfile(): Unit
    fun openReadingChats(): Unit
    fun openSearchHistory(searchText: String, selectedTab: Int): Unit
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun openStudyBuddy(): Unit
    fun openWordsPractice(selectedWords: List<Integer>): Unit
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit
    fun UnsupportedOperationException(target: "Super calls with default arguments not supported in this, openSearchHistory": function:): new
}
