package com.lolaspeak.lolaspeak.modules.words.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.List
import kotlin.Unit
import kotlin.coroutines.Continuation
class WordsPresenter : WordsPresenterInput {
    private var k: ,
    fun WordsPresenter(fragment: WeakReference<WordsFragmentInput>): public {
        fragment = fragment
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayLoaderState(visible)
    }
    fun presentProfile(): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayProfile()
    }
    fun presentAchievement(achievement: AchievementItem, isNew: Boolean): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayAchievement(achievement, isNew)
    }
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayStreakDayCompleted(streakProgress)
    }
    fun presentAchievements(achievements: List<AchievementItem>): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayAchievements(achievements)
    }
    fun presentLearnedCount(totalCompleted: Int, totalTodayCompleted: Int): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayLearnedCount(totalCompleted, totalTodayCompleted)
    }
    fun presentInProgressCount(totalInProgress: Int, totalTodayInProgress: Int): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayInProgressCount(totalInProgress, totalTodayInProgress)
    }
    fun presentStartButton(practiceAvailable: Boolean, expiresInMillis: Long): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayStartButton(practiceAvailable, expiresInMillis)
    }
    fun presentWordsCountModal(wordsCountItems: List<WordsCountItem>): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayWordsCountModal(wordsCountItems)
    }
    fun presentPaywall(source: Source): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayPaywall(source)
    }
    fun presentUserPacks(userPacks: List<WordsPack>): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayUserPacks(userPacks)
    }
    fun presentWordsCategories(categories: List<WordsCategory>): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayWordsCategories(categories)
    }
    fun presentWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayWordsList(wordsCollectionKind, packId, packTitle, packCover, packEmoji, difficulty, wordsCount)
    }
    fun presentWordsToLearn(useWordFromWidget: Boolean): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayWordsToLearn(useWordFromWidget)
    }
    fun presentWordsPractice(wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, difficulty: String, wordsCount: Int): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayWordsPractice(wordsCollectionKind, selectedWords, difficulty, wordsCount)
    }
    fun presentFiveStarRateModal(): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayFiveStarRateModal()
    }
    fun presentFirstWordsFeedbackModal(): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayFirstWordsFeedbackModal()
    }
    fun presentVocabularyTestInvitation(visible: Boolean): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayVocabularyTestInvitation(visible)
    }
    fun presentLanguageTest(startPracticeAfter: Boolean): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayLanguageTest(startPracticeAfter)
    }
    fun presentDailyWordsWidgetModal(): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayDailyWordsWidgetModal()
    }
    fun presentWordsAddedNotification(): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayWordsAddedNotification()
    }
    override suspend fun presentStartButtonTooltip(): Any {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput == null) {
        return Unit
        val displayStartButtonTooltip: Any = wordsFragmentInput.displayStartButtonTooltip(continuation)
        val displayStartButtonTooltip: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? displayStartButtonTooltip : Unit
    }
    override suspend fun presentInProgressTooltips(): Any {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput == null) {
        return Unit
        val displayInProgressTooltips: Any = wordsFragmentInput.displayInProgressTooltips(continuation)
        val displayInProgressTooltips: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? displayInProgressTooltips : Unit
    }
    override suspend fun presentLearnedTooltip(): Any {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput == null) {
        return Unit
        val displayLearnedTooltip: Any = wordsFragmentInput.displayLearnedTooltip(continuation)
        val displayLearnedTooltip: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? displayLearnedTooltip : Unit
    }
    fun presentWordsCollectionList(): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayWordsCollectionList()
    }
    fun presentWordsCollectionAdd(): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayWordsCollectionAdd()
    }
    fun presentLeaderboardResult(data: LeaderboardResultData): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayLeaderboardResult(data)
    }
    fun presentGiftPurchaseScreen(): Unit {
        val wordsFragmentInput: WordsFragmentInput = fragment.get()
        if (wordsFragmentInput != null) {
        wordsFragmentInput.displayGiftPurchaseScreen()
    }
}
