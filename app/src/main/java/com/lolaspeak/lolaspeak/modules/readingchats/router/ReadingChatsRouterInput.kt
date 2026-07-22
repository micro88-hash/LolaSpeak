package com.lolaspeak.lolaspeak.modules.readingchats.router

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty

interface ReadingChatsRouterInput {
    fun close()
    fun openChatPractice(chatId: Int, chatDifficulty: String)
    fun openFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String)
    fun openPaywall()
    fun openWinbackOffer()
    fun openChatDifficultySelector(difficulty: ChatDifficulty)
}
