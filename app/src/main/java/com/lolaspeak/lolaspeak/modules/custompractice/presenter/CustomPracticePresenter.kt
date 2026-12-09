package com.lolaspeak.lolaspeak.modules.custompractice.presenter

import com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import java.lang.ref.WeakReference

class CustomPracticePresenter(
    private val activity: WeakReference<CustomPracticeActivityInput>
) : CustomPracticePresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentHistoryItems(historyItems: List<SearchHistoryItem>) {
        activity.get()?.displayHistoryItems(historyItems)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }

    override fun presentChatPractice(chatId: Int, chatDifficulty: String) {
        activity.get()?.displayChatPractice(chatId, chatDifficulty)
    }

    override fun presentGrammarExercise(aiContentId: Int) {
        activity.get()?.displayGrammarExercise(aiContentId)
    }

    override fun presentGrammarSpeaking(aiContentId: Int) {
        activity.get()?.displayGrammarSpeaking(aiContentId)
    }

    override fun presentPhrasePack(packId: Int) {
        activity.get()?.displayPhrasePack(packId)
    }

    override fun presentWordsPractice(selectedWords: List<Int>) {
        activity.get()?.displayWordsPractice(selectedWords)
    }

    override fun presentWordsToLearn(aiContentId: Int) {
        activity.get()?.displayWordsToLearn(aiContentId)
    }

    override fun presentSkeletonVisibility(show: Boolean) {
        activity.get()?.displaySkeletonVisibility(show)
    }

    override fun presentGeneratedAiContentData(data: AiContentDisplayData, available: Boolean) {
        activity.get()?.displayGeneratedAiContentData(data, available)
    }

    override fun presentGeneratedAiContentVisibility(show: Boolean, animate: Boolean) {
        activity.get()?.displayGeneratedAiContentVisibility(show, animate)
    }

    override fun presentSendButtonVisibility(show: Boolean) {
        activity.get()?.displaySendButtonVisibility(show)
    }

    override fun presentSearchTypeIcon(type: AiTabLayoutItemType) {
        activity.get()?.displaySearchTypeIcon(type)
    }

    override fun presentSearchTypeTab(type: AiTabLayoutItemType) {
        activity.get()?.displaySearchTypeTab(type)
    }

    override fun presentTopPromptItems(items: List<SearchPromptItem>) {
        activity.get()?.displayTopPromptItems(items)
    }

    override fun presentBottomPromptItems(items: List<SearchPromptItem>) {
        activity.get()?.displayBottomPromptItems(items)
    }

    override fun presentNotFoundVisibility(show: Boolean) {
        activity.get()?.displayNotFoundVisibility(show)
    }

    override fun presentSearchText(text: String) {
        activity.get()?.displaySearchText(text)
    }

    override fun presentSearchNotFoundText(searchTerm: String) {
        activity.get()?.displaySearchNotFoundText(searchTerm)
    }

    override fun presentShowKeyboard() {
        activity.get()?.displayShowKeyboard()
    }

    override fun presentHideKeyboard() {
        activity.get()?.displayHideKeyboard()
    }

    override fun presentHistoryButtonVisibility(show: Boolean) {
        activity.get()?.displayHistoryButtonVisibility(show)
    }

    override fun presentHistoryItemsVisibility(show: Boolean) {
        activity.get()?.displayHistoryItemsVisibility(show)
    }

    override fun presentTopPromptsVisibility(show: Boolean) {
        activity.get()?.displayTopPromptsVisibility(show)
    }

    override fun presentBottomPromptsVisibility(show: Boolean) {
        activity.get()?.displayBottomPromptsVisibility(show)
    }

    override fun presentSearchTypeVisibility(show: Boolean) {
        activity.get()?.displaySearchTypeVisibility(show)
    }

    override fun presentSearchErrorState(show: Boolean) {
        activity.get()?.displaySearchErrorState(show)
    }

    override fun presentClearButtonVisibility(show: Boolean) {
        activity.get()?.displayClearButtonVisibility(show)
    }
}
