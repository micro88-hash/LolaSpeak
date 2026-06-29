package com.lolaspeak.lolaspeak.modules.speak.fragment

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import io.sentry.SentryReplayEvent
import java.util.List
interface SpeakFragmentInput {

    fun displayAchievement(achievement: AchievementItem): Unit
    fun displayAiContentTypeIcon(aiTabLayoutItemType: AiTabLayoutItemType): Unit
    fun displayChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean, isUserGenerated: Boolean): Unit
    fun displayCourse(id: Int): Unit
    fun displayCourseItems(items: List<SpeakListItem>): Unit
    fun displayCourseList(): Unit
    fun displayFreeSpeakingItems(items: List<SpeakListItem>): Unit
    fun displayFreeSpeakingList(): Unit
    fun displayGenerateCustomPracticeTooltip(): Unit
    fun displayGeneratedAiContentData(aiContent: AiContentDisplayData, available: Boolean): Unit
    fun displayGeneratedAiContentVisibility(visible: Boolean, animate: Boolean): Unit
    fun displayGiftPurchaseScreen(): Unit
    fun displayGrammarExercise(aiContentId: Int): Unit
    fun displayGrammarSpeaking(aiContentId: Int): Unit
    fun displayHeaderPromptItems(items: List<SearchPromptItem>): Unit
    fun displayHeaderPromptsVisibility(visible: Boolean): Unit
    fun displayHeaderSearchText(text: String): Unit
    fun displayLanguagesForStudyBuddy(): Unit
    fun displayLeaderboardResult(data: LeaderboardResultData): Unit
    fun displayLimitExceededMessage(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayPaywall(source: Source): Unit
    fun displayPhrasePack(packId: Int, isAiContent: Boolean): Unit
    fun displayPhrasePackList(): Unit
    fun displayProfile(): Unit
    fun displayPronunciationItems(items: List<SpeakListItem>): Unit
    fun displayReadingChatItems(items: List<SpeakListItem>): Unit
    fun displayReadingChats(): Unit
    fun displaySearchHistory(searchText: String, selectedTab: Int): Unit
    fun displaySearchHistoryButton(visible: Boolean): Unit
    fun displaySectionsOrder(sectionPositions: List<SpeakPracticeType>): Unit
    fun displaySkeletonVisibility(visible: Boolean): Unit
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun displayStudyBuddy(): Unit
    fun displayWordsPractice(selectedWords: List<Integer>): Unit
    fun displayWordsToLearn(aiContentId: Int): Unit
    fun preloadPreviewImages(urls: List<String>): Unit
    fun UnsupportedOperationException(target: "Super calls with default arguments not supported in this, displaySearchHistory": function:): new
}
