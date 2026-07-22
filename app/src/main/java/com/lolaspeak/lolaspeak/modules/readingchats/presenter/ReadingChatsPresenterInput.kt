package com.lolaspeak.lolaspeak.modules.readingchats.presenter

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem

interface ReadingChatsPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentChatPartners(chatPartners: List<ChatPartnerItem>)
    fun presentSelectedPartnerPreviews(
        chatPreviews: List<ChatPreviewItem>,
        animateChatPreviews: Boolean,
        difficulty: ChatDifficulty
    )
    fun presentChatPractice(chatId: Int, chatDifficulty: String)
    fun presentSelectedChatDifficulty(chatDifficulty: ChatDifficulty)
    fun presentChatDifficultySelector(difficulty: ChatDifficulty)
    fun presentFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String)
    fun presentPaywall()
    fun presentWinbackOffer()
    fun presentStartChatButton(available: Boolean, started: Boolean)
    fun presentChatDifficultyTooltip()
}
