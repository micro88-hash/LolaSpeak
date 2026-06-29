package com.lolaspeak.lolaspeak.modules.custompractice.presenter

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import java.util.List
interface CustomPracticePresenterInput {

    fun close(): Unit
    fun presentBottomPromptItems(items: List<SearchPromptItem>): Unit
    fun presentBottomPromptsVisibility(show: Boolean): Unit
    fun presentChatPractice(chatId: Int, chatDifficulty: String): Unit
    fun presentClearButtonVisibility(show: Boolean): Unit
    fun presentGeneratedAiContentData(data: AiContentDisplayData, available: Boolean): Unit
    fun presentGeneratedAiContentVisibility(show: Boolean, animate: Boolean): Unit
    fun presentGrammarExercise(aiContentId: Int): Unit
    fun presentGrammarSpeaking(aiContentId: Int): Unit
    fun presentHideKeyboard(): Unit
    fun presentHistoryButtonVisibility(show: Boolean): Unit
    fun presentHistoryItems(historyItems: List<SearchHistoryItem>): Unit
    fun presentHistoryItemsVisibility(show: Boolean): Unit
    fun presentNotFoundVisibility(show: Boolean): Unit
    fun presentPaywall(): Unit
    fun presentPhrasePack(packId: Int): Unit
    fun presentSearchErrorState(show: Boolean): Unit
    fun presentSearchNotFoundText(searchTerm: String): Unit
    fun presentSearchText(text: String): Unit
    fun presentSearchTypeIcon(type: AiTabLayoutItemType): Unit
    fun presentSearchTypeTab(type: AiTabLayoutItemType): Unit
    fun presentSearchTypeVisibility(show: Boolean): Unit
    fun presentSendButtonVisibility(show: Boolean): Unit
    fun presentShowKeyboard(): Unit
    fun presentSkeletonVisibility(show: Boolean): Unit
    fun presentTopPromptItems(items: List<SearchPromptItem>): Unit
    fun presentTopPromptsVisibility(show: Boolean): Unit
    fun presentWinbackOffer(): Unit
    fun presentWordsPractice(selectedWords: List<Integer>): Unit
    fun presentWordsToLearn(aiContentId: Int): Unit
}
