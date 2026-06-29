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
import io.sentry.SentryReplayEvent
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.List
class SpeakPresenter : SpeakPresenterInput {
    private var k: ,
    fun SpeakPresenter(fragment: WeakReference<SpeakFragmentInput>): public {
        fragment = fragment
    }
    fun preloadPreviewImages(urls: List<String>): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.preloadPreviewImages(urls)
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayLoaderState(visible)
    }
    fun presentCourse(id: Int): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayCourse(id)
    }
    fun presentPaywall(source: Source): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayPaywall(source)
    }
    fun presentPhrasePack(packId: Int, isAiContent: Boolean): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayPhrasePack(packId, isAiContent)
    }
    fun presentAchievement(achievement: AchievementItem): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayAchievement(achievement)
    }
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayStreakDayCompleted(streakProgress)
    }
    fun presentProfile(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayProfile()
    }
    fun presentCourseList(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayCourseList()
    }
    fun presentPhrasePackList(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayPhrasePackList()
    }
    fun presentFreeSpeakingList(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayFreeSpeakingList()
    }
    fun presentReadingChats(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayReadingChats()
    }
    fun presentSectionsOrder(sectionPositions: List<SpeakPracticeType>): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displaySectionsOrder(sectionPositions)
    }
    fun presentFreeSpeakingItems(items: List<SpeakListItem>): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayFreeSpeakingItems(items)
    }
    fun presentReadingChatItems(items: List<SpeakListItem>): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayReadingChatItems(items)
    }
    fun presentCourseItems(items: List<SpeakListItem>): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayCourseItems(items)
    }
    fun presentPronunciationItems(items: List<SpeakListItem>): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayPronunciationItems(items)
    }
    fun presentChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean, isUserGenerated: Boolean): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayChatPractice(chatId, chatDifficulty, isFreeSpeaking, isUserGenerated)
    }
    fun presentLeaderboardResult(data: LeaderboardResultData): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayLeaderboardResult(data)
    }
    fun presentGeneratedAiContentData(aiContent: AiContentDisplayData, available: Boolean): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayGeneratedAiContentData(aiContent, available)
    }
    fun presentHeaderPromptItems(items: List<SearchPromptItem>): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayHeaderPromptItems(items)
    }
    fun presentGeneratedAiContentVisibility(visible: Boolean, animate: Boolean): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayGeneratedAiContentVisibility(visible, animate)
    }
    fun presentHeaderPromptsVisibility(visible: Boolean): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayHeaderPromptsVisibility(visible)
    }
    fun presentSkeletonVisibility(visible: Boolean): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displaySkeletonVisibility(visible)
    }
    fun presentHeaderSearchText(text: String): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayHeaderSearchText(text)
    }
    fun presentLanguagesForStudyBuddy(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayLanguagesForStudyBuddy()
    }
    fun presentStudyBuddy(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayStudyBuddy()
    }
    fun presentLimitExceededMessage(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayLimitExceededMessage()
    }
    fun presentAiContentTypeIcon(aiTabLayoutItemType: AiTabLayoutItemType): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayAiContentTypeIcon(aiTabLayoutItemType)
    }
    fun presentWordsToLearn(aiContentId: Int): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayWordsToLearn(aiContentId)
    }
    fun presentWordsPractice(selectedWords: List<Integer>): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayWordsPractice(selectedWords)
    }
    fun presentGenerateCustomPracticeTooltip(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayGenerateCustomPracticeTooltip()
    }
    fun presentGrammarExercise(aiContentId: Int): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayGrammarExercise(aiContentId)
    }
    fun presentGrammarSpeaking(aiContentId: Int): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayGrammarSpeaking(aiContentId)
    }
    fun presentSearchHistory(searchText: String, selectedTab: Int): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displaySearchHistory(searchText, selectedTab)
    }
    fun presentSearchHistoryButton(visible: Boolean): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displaySearchHistoryButton(visible)
    }
    fun presentGiftPurchaseScreen(): Unit {
        val speakFragmentInput: SpeakFragmentInput = fragment.get()
        if (speakFragmentInput != null) {
        speakFragmentInput.displayGiftPurchaseScreen()
    }
}
