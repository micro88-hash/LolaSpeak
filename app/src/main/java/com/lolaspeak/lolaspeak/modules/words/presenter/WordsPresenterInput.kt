package com.lolaspeak.lolaspeak.modules.words.presenter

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
interface WordsPresenterInput {

    fun presentAchievement(achievement: AchievementItem, isNew: Boolean): Unit
    fun presentAchievements(achievements: List<AchievementItem>): Unit
    fun presentDailyWordsWidgetModal(): Unit
    fun presentFirstWordsFeedbackModal(): Unit
    fun presentFiveStarRateModal(): Unit
    fun presentGiftPurchaseScreen(): Unit
    fun presentInProgressCount(totalInProgress: Int, totalTodayInProgress: Int): Unit
    suspend fun presentInProgressTooltips(): Any
    fun presentLanguageTest(startPracticeAfter: Boolean): Unit
    fun presentLeaderboardResult(data: LeaderboardResultData): Unit
    fun presentLearnedCount(totalCompleted: Int, totalTodayCompleted: Int): Unit
    suspend fun presentLearnedTooltip(): Any
    fun presentLoaderState(visible: Boolean): Unit
    fun presentPaywall(source: Source): Unit
    fun presentProfile(): Unit
    fun presentStartButton(practiceAvailable: Boolean, expiresInMillis: Long): Unit
    suspend fun presentStartButtonTooltip(): Any
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun presentUserPacks(userPacks: List<WordsPack>): Unit
    fun presentVocabularyTestInvitation(visible: Boolean): Unit
    fun presentWordsAddedNotification(): Unit
    fun presentWordsCategories(categories: List<WordsCategory>): Unit
    fun presentWordsCollectionAdd(): Unit
    fun presentWordsCollectionList(): Unit
    fun presentWordsCountModal(wordsCountItems: List<WordsCountItem>): Unit
    fun presentWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit
    fun presentWordsPractice(wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, difficulty: String, wordsCount: Int): Unit
    fun presentWordsToLearn(useWordFromWidget: Boolean): Unit
}
