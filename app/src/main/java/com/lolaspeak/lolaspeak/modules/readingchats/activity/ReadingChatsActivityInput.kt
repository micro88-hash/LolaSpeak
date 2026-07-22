package com.lolaspeak.lolaspeak.modules.readingchats.activity

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem

interface ReadingChatsActivityInput {

    fun close(): Unit
    fun displayChatDifficultySelector(difficulty: ChatDifficulty): Unit
    fun displayChatDifficultyTooltip(): Unit
    fun displayChatPartners(chatPartners: List<ChatPartnerItem>): Unit
    fun displayChatPractice(chatId: Int, chatDifficulty: String): Unit
    fun displayFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayPaywall(): Unit
    fun displaySelectedChatDifficulty(chatDifficulty: ChatDifficulty): Unit
    fun displaySelectedPartnerPreviews(
        chatPreviews: List<ChatPreviewItem>,
        animateChatPreviews: Boolean,
        difficulty: ChatDifficulty
    ): Unit
    fun displayStartChatButton(buttonTextKey: Int, available: Boolean): Unit
    fun displayWinbackOffer(): Unit
}
