package com.lolaspeak.lolaspeak.modules.words.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
interface WordsRouterInput {

    fun openAchievement(achievement: AchievementItem, isNew: Boolean): Unit
    fun openDailyWordsWidgetModal(): Unit
    fun openFirstWordsFeedbackModal(): Unit
    fun openFiveStarRateModal(): Unit
    fun openGiftPurchaseScreen(): Unit
    fun openLanguageTest(launcher: ActivityResultLauncher<Intent>, startPracticeAfter: Boolean): Unit
    fun openLeaderboardResult(data: LeaderboardResultData): Unit
    fun openPaywall(source: Source): Unit
    fun openProfile(): Unit
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun openWordsCollectionAdd(): Unit
    fun openWordsCollectionList(): Unit
    fun openWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, difficulty: String, wordsCount: Int): Unit
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, useWordFromWidget: Boolean): Unit
}
