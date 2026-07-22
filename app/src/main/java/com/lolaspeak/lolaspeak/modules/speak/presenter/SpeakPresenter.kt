package com.lolaspeak.lolaspeak.modules.speak.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class SpeakPresenter(
    private val fragment: WeakReference<SpeakFragmentInput>
) : SpeakPresenterInput {

    override fun preloadPreviewImages(urls: List<String>) {
        fragment.get()?.preloadPreviewImages(urls)
    }

    override fun presentLoaderState(visible: Boolean) {
        fragment.get()?.displayLoaderState(visible)
    }

    override fun presentCourse(id: Int) {
        fragment.get()?.displayCourse(id)
    }

    override fun presentPaywall(source: Source) {
        fragment.get()?.displayPaywall(source)
    }

    override fun presentPhrasePack(packId: Int, isAiContent: Boolean) {
        fragment.get()?.displayPhrasePack(packId, isAiContent)
    }

    override fun presentAchievement(achievement: AchievementItem) {
        fragment.get()?.displayAchievement(achievement)
    }

    override fun presentStreakDayCompleted(streakProgress: StreakProgress) {
        fragment.get()?.displayStreakDayCompleted(streakProgress)
    }

    override fun presentProfile() {
        fragment.get()?.displayProfile()
    }

    override fun presentCourseList() {
        fragment.get()?.displayCourseList()
    }

    override fun presentPhrasePackList() {
        fragment.get()?.displayPhrasePackList()
    }

    override fun presentFreeSpeakingList() {
        fragment.get()?.displayFreeSpeakingList()
    }

    override fun presentReadingChats() {
        fragment.get()?.displayReadingChats()
    }

    override fun presentSectionsOrder(sectionPositions: List<SpeakPracticeType>) {
        fragment.get()?.displaySectionsOrder(sectionPositions)
    }

    override fun presentFreeSpeakingItems(items: List<SpeakListItem>) {
        fragment.get()?.displayFreeSpeakingItems(items)
    }

    override fun presentReadingChatItems(items: List<SpeakListItem>) {
        fragment.get()?.displayReadingChatItems(items)
    }

    override fun presentCourseItems(items: List<SpeakListItem>) {
        fragment.get()?.displayCourseItems(items)
    }

    override fun presentPronunciationItems(items: List<SpeakListItem>) {
        fragment.get()?.displayPronunciationItems(items)
    }

    override fun presentChatPractice(
        chatId: Int,
        chatDifficulty: String,
        isFreeSpeaking: Boolean,
        isUserGenerated: Boolean
    ) {
        fragment.get()?.displayChatPractice(chatId, chatDifficulty, isFreeSpeaking, isUserGenerated)
    }

    override fun presentLeaderboardResult(data: LeaderboardResultData) {
        fragment.get()?.displayLeaderboardResult(data)
    }

    override fun presentGeneratedAiContentData(aiContent: AiContentDisplayData, available: Boolean) {
        fragment.get()?.displayGeneratedAiContentData(aiContent, available)
    }

    override fun presentHeaderPromptItems(items: List<SearchPromptItem>) {
        fragment.get()?.displayHeaderPromptItems(items)
    }

    override fun presentGeneratedAiContentVisibility(visible: Boolean, animate: Boolean) {
        fragment.get()?.displayGeneratedAiContentVisibility(visible, animate)
    }

    override fun presentHeaderPromptsVisibility(visible: Boolean) {
        fragment.get()?.displayHeaderPromptsVisibility(visible)
    }

    override fun presentSkeletonVisibility(visible: Boolean) {
        fragment.get()?.displaySkeletonVisibility(visible)
    }

    override fun presentHeaderSearchText(text: String) {
        fragment.get()?.displayHeaderSearchText(text)
    }

    override fun presentLanguagesForStudyBuddy() {
        fragment.get()?.displayLanguagesForStudyBuddy()
    }

    override fun presentStudyBuddy() {
        fragment.get()?.displayStudyBuddy()
    }

    override fun presentLimitExceededMessage() {
        fragment.get()?.displayLimitExceededMessage()
    }

    override fun presentAiContentTypeIcon(aiTabLayoutItemType: AiTabLayoutItemType) {
        fragment.get()?.displayAiContentTypeIcon(aiTabLayoutItemType)
    }

    override fun presentWordsToLearn(aiContentId: Int) {
        fragment.get()?.displayWordsToLearn(aiContentId)
    }

    override fun presentWordsPractice(selectedWords: List<Int>) {
        fragment.get()?.displayWordsPractice(selectedWords)
    }

    override fun presentGenerateCustomPracticeTooltip() {
        fragment.get()?.displayGenerateCustomPracticeTooltip()
    }

    override fun presentGrammarExercise(aiContentId: Int) {
        fragment.get()?.displayGrammarExercise(aiContentId)
    }

    override fun presentGrammarSpeaking(aiContentId: Int) {
        fragment.get()?.displayGrammarSpeaking(aiContentId)
    }

    override fun presentSearchHistory(searchText: String, selectedTab: Int) {
        fragment.get()?.displaySearchHistory(searchText, selectedTab)
    }

    override fun presentSearchHistoryButton(visible: Boolean) {
        fragment.get()?.displaySearchHistoryButton(visible)
    }

    override fun presentGiftPurchaseScreen() {
        fragment.get()?.displayGiftPurchaseScreen()
    }
}
