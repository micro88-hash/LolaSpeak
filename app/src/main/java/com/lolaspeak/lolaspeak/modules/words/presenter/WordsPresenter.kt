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
import java.lang.ref.WeakReference

class WordsPresenter(
    private val fragment: WeakReference<WordsFragmentInput>
) : WordsPresenterInput {

    override fun presentLoaderState(visible: Boolean) {
        fragment.get()?.displayLoaderState(visible)
    }

    override fun presentProfile() {
        fragment.get()?.displayProfile()
    }

    override fun presentAchievement(achievement: AchievementItem, isNew: Boolean) {
        fragment.get()?.displayAchievement(achievement, isNew)
    }

    override fun presentStreakDayCompleted(streakProgress: StreakProgress) {
        fragment.get()?.displayStreakDayCompleted(streakProgress)
    }

    override fun presentAchievements(achievements: List<AchievementItem>) {
        fragment.get()?.displayAchievements(achievements)
    }

    override fun presentLearnedCount(totalCompleted: Int, totalTodayCompleted: Int) {
        fragment.get()?.displayLearnedCount(totalCompleted, totalTodayCompleted)
    }

    override fun presentInProgressCount(totalInProgress: Int, totalTodayInProgress: Int) {
        fragment.get()?.displayInProgressCount(totalInProgress, totalTodayInProgress)
    }

    override fun presentStartButton(practiceAvailable: Boolean, expiresInMillis: Long) {
        fragment.get()?.displayStartButton(practiceAvailable, expiresInMillis)
    }

    override fun presentWordsCountModal(wordsCountItems: List<WordsCountItem>) {
        fragment.get()?.displayWordsCountModal(wordsCountItems)
    }

    override fun presentPaywall(source: Source) {
        fragment.get()?.displayPaywall(source)
    }

    override fun presentUserPacks(userPacks: List<WordsPack>) {
        fragment.get()?.displayUserPacks(userPacks)
    }

    override fun presentWordsCategories(categories: List<WordsCategory>) {
        fragment.get()?.displayWordsCategories(categories)
    }

    override fun presentWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    ) {
        fragment.get()?.displayWordsList(
            wordsCollectionKind,
            packId,
            packTitle,
            packCover,
            packEmoji,
            difficulty,
            wordsCount
        )
    }

    override fun presentWordsToLearn(useWordFromWidget: Boolean) {
        fragment.get()?.displayWordsToLearn(useWordFromWidget)
    }

    override fun presentWordsPractice(
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        difficulty: String,
        wordsCount: Int
    ) {
        fragment.get()?.displayWordsPractice(wordsCollectionKind, selectedWords, difficulty, wordsCount)
    }

    override fun presentFiveStarRateModal() {
        fragment.get()?.displayFiveStarRateModal()
    }

    override fun presentFirstWordsFeedbackModal() {
        fragment.get()?.displayFirstWordsFeedbackModal()
    }

    override fun presentVocabularyTestInvitation(visible: Boolean) {
        fragment.get()?.displayVocabularyTestInvitation(visible)
    }

    override fun presentLanguageTest(startPracticeAfter: Boolean) {
        fragment.get()?.displayLanguageTest(startPracticeAfter)
    }

    override fun presentDailyWordsWidgetModal() {
        fragment.get()?.displayDailyWordsWidgetModal()
    }

    override fun presentWordsAddedNotification() {
        fragment.get()?.displayWordsAddedNotification()
    }

    override suspend fun presentStartButtonTooltip() {
        fragment.get()?.displayStartButtonTooltip()
    }

    override suspend fun presentInProgressTooltips() {
        fragment.get()?.displayInProgressTooltips()
    }

    override suspend fun presentLearnedTooltip() {
        fragment.get()?.displayLearnedTooltip()
    }

    override fun presentWordsCollectionList() {
        fragment.get()?.displayWordsCollectionList()
    }

    override fun presentWordsCollectionAdd() {
        fragment.get()?.displayWordsCollectionAdd()
    }

    override fun presentLeaderboardResult(data: LeaderboardResultData) {
        fragment.get()?.displayLeaderboardResult(data)
    }

    override fun presentGiftPurchaseScreen() {
        fragment.get()?.displayGiftPurchaseScreen()
    }
}
