package com.lolaspeak.lolaspeak.modules.words.fragment

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface WordsFragmentInput {
    fun displayLoaderState(visible: Boolean)
    fun displayProfile()
    fun displayAchievement(achievement: AchievementItem, isNew: Boolean)
    fun displayStreakDayCompleted(streakProgress: StreakProgress)
    fun displayAchievements(achievements: List<AchievementItem>)
    fun displayLearnedCount(totalCompleted: Int, totalTodayCompleted: Int)
    fun displayInProgressCount(totalInProgress: Int, totalTodayInProgress: Int)
    fun displayStartButton(practiceAvailable: Boolean, expiresInMillis: Long)
    fun displayWordsCountModal(wordsCountItems: List<WordsCountItem>)
    fun displayPaywall(source: Source)
    fun displayUserPacks(userPacks: List<WordsPack>)
    fun displayWordsCategories(categories: List<WordsCategory>)
    fun displayWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    )
    fun displayWordsToLearn(useWordFromWidget: Boolean)
    fun displayWordsPractice(
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        difficulty: String,
        wordsCount: Int
    )
    fun displayFiveStarRateModal()
    fun displayFirstWordsFeedbackModal()
    fun displayVocabularyTestInvitation(visible: Boolean)
    fun displayLanguageTest(startPracticeAfter: Boolean)
    fun displayDailyWordsWidgetModal()
    fun displayWordsAddedNotification()
    suspend fun displayStartButtonTooltip()
    suspend fun displayInProgressTooltips()
    suspend fun displayLearnedTooltip()
    fun displayWordsCollectionList()
    fun displayWordsCollectionAdd()
    fun displayLeaderboardResult(data: LeaderboardResultData)
    fun displayGiftPurchaseScreen()
}
