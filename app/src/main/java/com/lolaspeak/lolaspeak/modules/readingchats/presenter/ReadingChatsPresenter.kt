package com.lolaspeak.lolaspeak.modules.readingchats.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
import java.lang.ref.WeakReference
import java.util.List
class ReadingChatsPresenter : ReadingChatsPresenterInput {
    private var xi: ,
    fun ReadingChatsPresenter(activity: WeakReference<ReadingChatsActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displayLoaderState(visible)
    }
    fun presentChatPartners(chatPartners: List<ChatPartnerItem>): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displayChatPartners(chatPartners)
    }
    fun presentSelectedPartnerPreviews(chatPreviews: List<ChatPreviewItem>, animateChatPreviews: Boolean, difficulty: ChatDifficulty): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displaySelectedPartnerPreviews(chatPreviews, animateChatPreviews, difficulty)
    }
    fun presentChatPractice(chatId: Int, chatDifficulty: String): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displayChatPractice(chatId, chatDifficulty)
    }
    fun presentSelectedChatDifficulty(chatDifficulty: ChatDifficulty): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displaySelectedChatDifficulty(chatDifficulty)
    }
    fun presentChatDifficultySelector(difficulty: ChatDifficulty): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displayChatDifficultySelector(difficulty)
    }
    fun presentFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displayFeedbackModal(feedbackKind, chatId, chatDifficulty)
    }
    fun presentPaywall(): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displayWinbackOffer()
    }
    fun presentStartChatButton(available: Boolean, started: Boolean): Unit {
        int i
        if (!available) {
        i = R.string.screen_journey_unlock
        } else if (started) {
        i = R.string.common_continue
        } else {
        i = R.string.screen_chats_action_button_label
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displayStartChatButton(i, available)
    }
    fun presentChatDifficultyTooltip(): Unit {
        val readingChatsActivityInput: ReadingChatsActivityInput = activity.get()
        if (readingChatsActivityInput != null) {
        readingChatsActivityInput.displayChatDifficultyTooltip()
    }
}
