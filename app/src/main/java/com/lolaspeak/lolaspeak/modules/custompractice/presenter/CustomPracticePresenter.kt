package com.lolaspeak.lolaspeak.modules.custompractice.presenter

import com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import java.lang.ref.WeakReference
import java.util.List
class CustomPracticePresenter : CustomPracticePresenterInput {
    private var k: ,
    fun CustomPracticePresenter(activity: WeakReference<CustomPracticeActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.close()
    }
    fun presentHistoryItems(historyItems: List<SearchHistoryItem>): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayHistoryItems(historyItems)
    }
    fun presentPaywall(): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayWinbackOffer()
    }
    fun presentChatPractice(chatId: Int, chatDifficulty: String): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayChatPractice(chatId, chatDifficulty)
    }
    fun presentGrammarExercise(aiContentId: Int): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayGrammarExercise(aiContentId)
    }
    fun presentGrammarSpeaking(aiContentId: Int): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayGrammarSpeaking(aiContentId)
    }
    fun presentPhrasePack(packId: Int): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayPhrasePack(packId)
    }
    fun presentWordsPractice(selectedWords: List<Integer>): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayWordsPractice(selectedWords)
    }
    fun presentWordsToLearn(aiContentId: Int): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayWordsToLearn(aiContentId)
    }
    fun presentSkeletonVisibility(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displaySkeletonVisibility(show)
    }
    fun presentGeneratedAiContentData(data: AiContentDisplayData, available: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayGeneratedAiContentData(data, available)
    }
    fun presentGeneratedAiContentVisibility(show: Boolean, animate: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayGeneratedAiContentVisibility(show, animate)
    }
    fun presentSendButtonVisibility(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displaySendButtonVisibility(show)
    }
    fun presentSearchTypeIcon(type: AiTabLayoutItemType): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displaySearchTypeIcon(type)
    }
    fun presentSearchTypeTab(type: AiTabLayoutItemType): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displaySearchTypeTab(type)
    }
    fun presentTopPromptItems(items: List<SearchPromptItem>): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayTopPromptItems(items)
    }
    fun presentBottomPromptItems(items: List<SearchPromptItem>): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayBottomPromptItems(items)
    }
    fun presentNotFoundVisibility(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayNotFoundVisibility(show)
    }
    fun presentSearchText(text: String): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displaySearchText(text)
    }
    fun presentSearchNotFoundText(searchTerm: String): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displaySearchNotFoundText(searchTerm)
    }
    fun presentShowKeyboard(): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayShowKeyboard()
    }
    fun presentHideKeyboard(): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayHideKeyboard()
    }
    fun presentHistoryButtonVisibility(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayHistoryButtonVisibility(show)
    }
    fun presentHistoryItemsVisibility(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayHistoryItemsVisibility(show)
    }
    fun presentTopPromptsVisibility(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayTopPromptsVisibility(show)
    }
    fun presentBottomPromptsVisibility(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayBottomPromptsVisibility(show)
    }
    fun presentSearchTypeVisibility(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displaySearchTypeVisibility(show)
    }
    fun presentSearchErrorState(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displaySearchErrorState(show)
    }
    fun presentClearButtonVisibility(show: Boolean): Unit {
        val customPracticeActivityInput: CustomPracticeActivityInput = activity.get()
        if (customPracticeActivityInput != null) {
        customPracticeActivityInput.displayClearButtonVisibility(show)
    }
}
