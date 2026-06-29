package com.lolaspeak.lolaspeak.modules.words.fragment

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
import kotlin.Unit
import kotlin.coroutines.Continuation
interface WordsFragmentInput {

    fun displayAchievement(achievement: AchievementItem, isNew: Boolean): Unit
    fun displayAchievements(achievements: List<AchievementItem>): Unit
    fun displayDailyWordsWidgetModal(): Unit
    fun displayFirstWordsFeedbackModal(): Unit
    fun displayFiveStarRateModal(): Unit
    fun displayGiftPurchaseScreen(): Unit
    fun displayInProgressCount(totalInProgress: Int, totalTodayInProgress: Int): Unit
    suspend fun displayInProgressTooltips(): Any
    fun displayLanguageTest(startPracticeAfter: Boolean): Unit
    fun displayLeaderboardResult(data: LeaderboardResultData): Unit
    fun displayLearnedCount(totalCompleted: Int, totalTodayCompleted: Int): Unit
    suspend fun displayLearnedTooltip(): Any
    fun displayLoaderState(visible: Boolean): Unit
    fun displayPaywall(source: Source): Unit
    fun displayProfile(): Unit
    fun displayStartButton(practiceAvailable: Boolean, expiresInMillis: Long): Unit
    suspend fun displayStartButtonTooltip(): Any
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun displayUserPacks(userPacks: List<WordsPack>): Unit
    fun displayVocabularyTestInvitation(visible: Boolean): Unit
    fun displayWordsAddedNotification(): Unit
    fun displayWordsCategories(categories: List<WordsCategory>): Unit
    fun displayWordsCollectionAdd(): Unit
    fun displayWordsCollectionList(): Unit
    fun displayWordsCountModal(wordsCountItems: List<WordsCountItem>): Unit
    fun displayWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit
    fun displayWordsPractice(wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, difficulty: String, wordsCount: Int): Unit
    fun displayWordsToLearn(useWordFromWidget: Boolean): Unit
}
