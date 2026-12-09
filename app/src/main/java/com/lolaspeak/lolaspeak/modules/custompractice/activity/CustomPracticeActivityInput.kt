package com.lolaspeak.lolaspeak.modules.custompractice.activity

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem

interface CustomPracticeActivityInput {
    fun close()
    fun displayHistoryItems(historyItems: List<SearchHistoryItem>)
    fun displayPaywall()
    fun displayWinbackOffer()
    fun displayChatPractice(chatId: Int, chatDifficulty: String)
    fun displayGrammarExercise(aiContentId: Int)
    fun displayGrammarSpeaking(aiContentId: Int)
    fun displayPhrasePack(packId: Int)
    fun displayWordsPractice(selectedWords: List<Int>)
    fun displayWordsToLearn(aiContentId: Int)
    fun displaySkeletonVisibility(show: Boolean)
    fun displayGeneratedAiContentData(data: AiContentDisplayData, available: Boolean)
    fun displayGeneratedAiContentVisibility(show: Boolean, animate: Boolean)
    fun displaySendButtonVisibility(show: Boolean)
    fun displaySearchTypeIcon(type: AiTabLayoutItemType)
    fun displaySearchTypeTab(type: AiTabLayoutItemType)
    fun displayTopPromptItems(items: List<SearchPromptItem>)
    fun displayBottomPromptItems(items: List<SearchPromptItem>)
    fun displayNotFoundVisibility(show: Boolean)
    fun displaySearchText(text: String)
    fun displaySearchNotFoundText(searchTerm: String)
    fun displayShowKeyboard()
    fun displayHideKeyboard()
    fun displayHistoryButtonVisibility(show: Boolean)
    fun displayHistoryItemsVisibility(show: Boolean)
    fun displayTopPromptsVisibility(show: Boolean)
    fun displayBottomPromptsVisibility(show: Boolean)
    fun displaySearchTypeVisibility(show: Boolean)
    fun displaySearchErrorState(show: Boolean)
    fun displayClearButtonVisibility(show: Boolean)
}
