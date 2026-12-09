package com.lolaspeak.lolaspeak.modules.words.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface WordsPresenterInput {
    fun presentLoaderState(visible: Boolean)
    fun presentProfile()
    fun presentAchievement(achievement: AchievementItem, isNew: Boolean)
    fun presentStreakDayCompleted(streakProgress: StreakProgress)
    fun presentAchievements(achievements: List<AchievementItem>)
    fun presentLearnedCount(totalCompleted: Int, totalTodayCompleted: Int)
    fun presentInProgressCount(totalInProgress: Int, totalTodayInProgress: Int)
    fun presentStartButton(practiceAvailable: Boolean, expiresInMillis: Long)
    fun presentWordsCountModal(wordsCountItems: List<WordsCountItem>)
    fun presentPaywall(source: Source)
    fun presentUserPacks(userPacks: List<WordsPack>)
    fun presentWordsCategories(categories: List<WordsCategory>)
    fun presentWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    )
    fun presentWordsToLearn(useWordFromWidget: Boolean)
    fun presentWordsPractice(
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        difficulty: String,
        wordsCount: Int
    )
    fun presentFiveStarRateModal()
    fun presentFirstWordsFeedbackModal()
    fun presentVocabularyTestInvitation(visible: Boolean)
    fun presentLanguageTest(startPracticeAfter: Boolean)
    fun presentDailyWordsWidgetModal()
    fun presentWordsAddedNotification()
    suspend fun presentStartButtonTooltip()
    suspend fun presentInProgressTooltips()
    suspend fun presentLearnedTooltip()
    fun presentWordsCollectionList()
    fun presentWordsCollectionAdd()
    fun presentLeaderboardResult(data: LeaderboardResultData)
    fun presentGiftPurchaseScreen()
}
