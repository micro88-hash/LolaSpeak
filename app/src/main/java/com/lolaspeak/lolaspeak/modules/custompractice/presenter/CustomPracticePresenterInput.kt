package com.lolaspeak.lolaspeak.modules.custompractice.presenter

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem

interface CustomPracticePresenterInput {
    fun close()
    fun presentHistoryItems(historyItems: List<SearchHistoryItem>)
    fun presentPaywall()
    fun presentWinbackOffer()
    fun presentChatPractice(chatId: Int, chatDifficulty: String)
    fun presentGrammarExercise(aiContentId: Int)
    fun presentGrammarSpeaking(aiContentId: Int)
    fun presentPhrasePack(packId: Int)
    fun presentWordsPractice(selectedWords: List<Int>)
    fun presentWordsToLearn(aiContentId: Int)
    fun presentSkeletonVisibility(show: Boolean)
    fun presentGeneratedAiContentData(data: AiContentDisplayData, available: Boolean)
    fun presentGeneratedAiContentVisibility(show: Boolean, animate: Boolean)
    fun presentSendButtonVisibility(show: Boolean)
    fun presentSearchTypeIcon(type: AiTabLayoutItemType)
    fun presentSearchTypeTab(type: AiTabLayoutItemType)
    fun presentTopPromptItems(items: List<SearchPromptItem>)
    fun presentBottomPromptItems(items: List<SearchPromptItem>)
    fun presentNotFoundVisibility(show: Boolean)
    fun presentSearchText(text: String)
    fun presentSearchNotFoundText(searchTerm: String)
    fun presentShowKeyboard()
    fun presentHideKeyboard()
    fun presentHistoryButtonVisibility(show: Boolean)
    fun presentHistoryItemsVisibility(show: Boolean)
    fun presentTopPromptsVisibility(show: Boolean)
    fun presentBottomPromptsVisibility(show: Boolean)
    fun presentSearchTypeVisibility(show: Boolean)
    fun presentSearchErrorState(show: Boolean)
    fun presentClearButtonVisibility(show: Boolean)
}
