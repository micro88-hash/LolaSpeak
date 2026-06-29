package com.lolaspeak.lolaspeak.modules.freespeaking.router

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
interface FreeSpeakingRouterInput {

    fun close(): Unit
    fun openCategoryTopicItemsList(category: FreeSpeakingCategoryItem): Unit
    fun openChatPractice(chatId: Int, chatDifficulty: String): Unit
    fun openFeedbackModal(topicId: Int): Unit
    fun openLockedContentHint(): Unit
    fun openMyTopicItemsList(): Unit
    fun openPaywall(): Unit
    fun openWinbackOffer(): Unit
}
