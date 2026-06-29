package com.lolaspeak.lolaspeak.modules.readingchats.presenter

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
import java.util.List
interface ReadingChatsPresenterInput {

    fun close(): Unit
    fun presentChatDifficultySelector(difficulty: ChatDifficulty): Unit
    fun presentChatDifficultyTooltip(): Unit
    fun presentChatPartners(chatPartners: List<ChatPartnerItem>): Unit
    fun presentChatPractice(chatId: Int, chatDifficulty: String): Unit
    fun presentFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentPaywall(): Unit
    fun presentSelectedChatDifficulty(chatDifficulty: ChatDifficulty): Unit
    fun presentSelectedPartnerPreviews(chatPreviews: List<ChatPreviewItem>, animateChatPreviews: Boolean, difficulty: ChatDifficulty): Unit
    fun presentStartChatButton(available: Boolean, started: Boolean): Unit
    fun presentWinbackOffer(): Unit
}
