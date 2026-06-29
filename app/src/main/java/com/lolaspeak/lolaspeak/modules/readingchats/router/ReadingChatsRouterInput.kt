package com.lolaspeak.lolaspeak.modules.readingchats.router

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
interface ReadingChatsRouterInput {

    fun close(): Unit
    fun openChatDifficultySelector(difficulty: ChatDifficulty): Unit
    fun openChatPractice(chatId: Int, chatDifficulty: String): Unit
    fun openFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String): Unit
    fun openPaywall(): Unit
    fun openWinbackOffer(): Unit
}
