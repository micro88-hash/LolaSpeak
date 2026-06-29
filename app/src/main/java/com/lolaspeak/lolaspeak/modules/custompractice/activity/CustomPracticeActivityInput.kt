package com.lolaspeak.lolaspeak.modules.custompractice.activity

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import java.util.List
interface CustomPracticeActivityInput {

    fun close(): Unit
    fun displayBottomPromptItems(items: List<SearchPromptItem>): Unit
    fun displayBottomPromptsVisibility(show: Boolean): Unit
    fun displayChatPractice(chatId: Int, chatDifficulty: String): Unit
    fun displayClearButtonVisibility(show: Boolean): Unit
    fun displayGeneratedAiContentData(data: AiContentDisplayData, available: Boolean): Unit
    fun displayGeneratedAiContentVisibility(show: Boolean, animate: Boolean): Unit
    fun displayGrammarExercise(aiContentId: Int): Unit
    fun displayGrammarSpeaking(aiContentId: Int): Unit
    fun displayHideKeyboard(): Unit
    fun displayHistoryButtonVisibility(show: Boolean): Unit
    fun displayHistoryItems(historyItems: List<SearchHistoryItem>): Unit
    fun displayHistoryItemsVisibility(show: Boolean): Unit
    fun displayNotFoundVisibility(show: Boolean): Unit
    fun displayPaywall(): Unit
    fun displayPhrasePack(packId: Int): Unit
    fun displaySearchErrorState(show: Boolean): Unit
    fun displaySearchNotFoundText(searchTerm: String): Unit
    fun displaySearchText(text: String): Unit
    fun displaySearchTypeIcon(type: AiTabLayoutItemType): Unit
    fun displaySearchTypeTab(type: AiTabLayoutItemType): Unit
    fun displaySearchTypeVisibility(show: Boolean): Unit
    fun displaySendButtonVisibility(show: Boolean): Unit
    fun displayShowKeyboard(): Unit
    fun displaySkeletonVisibility(show: Boolean): Unit
    fun displayTopPromptItems(items: List<SearchPromptItem>): Unit
    fun displayTopPromptsVisibility(show: Boolean): Unit
    fun displayWinbackOffer(): Unit
    fun displayWordsPractice(selectedWords: List<Integer>): Unit
    fun displayWordsToLearn(aiContentId: Int): Unit
}
