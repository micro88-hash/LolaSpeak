package com.lolaspeak.lolaspeak.modules.speak.presenter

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
interface SpeakPresenterInput {

    fun preloadPreviewImages(urls: List<String>): Unit
    fun presentAchievement(achievement: AchievementItem): Unit
    fun presentAiContentTypeIcon(aiTabLayoutItemType: AiTabLayoutItemType): Unit
    fun presentChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean, isUserGenerated: Boolean): Unit
    fun presentCourse(id: Int): Unit
    fun presentCourseItems(items: List<SpeakListItem>): Unit
    fun presentCourseList(): Unit
    fun presentFreeSpeakingItems(items: List<SpeakListItem>): Unit
    fun presentFreeSpeakingList(): Unit
    fun presentGenerateCustomPracticeTooltip(): Unit
    fun presentGeneratedAiContentData(aiContent: AiContentDisplayData, available: Boolean): Unit
    fun presentGeneratedAiContentVisibility(visible: Boolean, animate: Boolean): Unit
    fun presentGiftPurchaseScreen(): Unit
    fun presentGrammarExercise(aiContentId: Int): Unit
    fun presentGrammarSpeaking(aiContentId: Int): Unit
    fun presentHeaderPromptItems(items: List<SearchPromptItem>): Unit
    fun presentHeaderPromptsVisibility(visible: Boolean): Unit
    fun presentHeaderSearchText(text: String): Unit
    fun presentLanguagesForStudyBuddy(): Unit
    fun presentLeaderboardResult(data: LeaderboardResultData): Unit
    fun presentLimitExceededMessage(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentPaywall(source: Source): Unit
    fun presentPhrasePack(packId: Int, isAiContent: Boolean): Unit
    fun presentPhrasePackList(): Unit
    fun presentProfile(): Unit
    fun presentPronunciationItems(items: List<SpeakListItem>): Unit
    fun presentReadingChatItems(items: List<SpeakListItem>): Unit
    fun presentReadingChats(): Unit
    fun presentSearchHistory(searchText: String, selectedTab: Int): Unit
    fun presentSearchHistoryButton(visible: Boolean): Unit
    fun presentSectionsOrder(sectionPositions: List<SpeakPracticeType>): Unit
    fun presentSkeletonVisibility(visible: Boolean): Unit
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun presentStudyBuddy(): Unit
    fun presentWordsPractice(selectedWords: List<Integer>): Unit
    fun presentWordsToLearn(aiContentId: Int): Unit
    fun UnsupportedOperationException(target: "Super calls with default arguments not supported in this, presentSearchHistory": function:): new
}
