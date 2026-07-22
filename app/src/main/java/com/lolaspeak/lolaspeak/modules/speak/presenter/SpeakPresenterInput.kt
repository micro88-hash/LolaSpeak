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

interface SpeakPresenterInput {
    fun preloadPreviewImages(urls: List<String>)
    fun presentCourse(id: Int)
    fun presentPaywall(source: Source)
    fun presentPhrasePack(packId: Int, isAiContent: Boolean)
    fun presentAchievement(achievement: AchievementItem)
    fun presentStreakDayCompleted(streakProgress: StreakProgress)
    fun presentProfile()
    fun presentCourseList()
    fun presentPhrasePackList()
    fun presentFreeSpeakingList()
    fun presentLoaderState(visible: Boolean)
    fun presentReadingChats()
    fun presentSectionsOrder(sectionPositions: List<SpeakPracticeType>)
    fun presentFreeSpeakingItems(items: List<SpeakListItem>)
    fun presentReadingChatItems(items: List<SpeakListItem>)
    fun presentCourseItems(items: List<SpeakListItem>)
    fun presentPronunciationItems(items: List<SpeakListItem>)
    fun presentChatPractice(
        chatId: Int,
        chatDifficulty: String,
        isFreeSpeaking: Boolean,
        isUserGenerated: Boolean
    )
    fun presentLeaderboardResult(data: LeaderboardResultData)
    fun presentGeneratedAiContentData(aiContent: AiContentDisplayData, available: Boolean)
    fun presentHeaderPromptItems(items: List<SearchPromptItem>)
    fun presentGeneratedAiContentVisibility(visible: Boolean, animate: Boolean)
    fun presentHeaderPromptsVisibility(visible: Boolean)
    fun presentSkeletonVisibility(visible: Boolean)
    fun presentHeaderSearchText(text: String)
    fun presentLanguagesForStudyBuddy()
    fun presentStudyBuddy()
    fun presentLimitExceededMessage()
    fun presentAiContentTypeIcon(aiTabLayoutItemType: AiTabLayoutItemType)
    fun presentWordsToLearn(aiContentId: Int)
    fun presentWordsPractice(selectedWords: List<Int>)
    fun presentGenerateCustomPracticeTooltip()
    fun presentGrammarExercise(aiContentId: Int)
    fun presentGrammarSpeaking(aiContentId: Int)
    fun presentSearchHistory(searchText: String = "", selectedTab: Int = -1)
    fun presentSearchHistoryButton(visible: Boolean)
    fun presentGiftPurchaseScreen()
}
