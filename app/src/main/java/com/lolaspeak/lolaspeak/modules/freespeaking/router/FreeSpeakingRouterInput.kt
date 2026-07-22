package com.lolaspeak.lolaspeak.modules.freespeaking.router

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem

interface FreeSpeakingRouterInput {
    fun close()
    fun openCategoryTopicItemsList(category: FreeSpeakingCategoryItem)
    fun openChatPractice(chatId: Int, chatDifficulty: String)
    fun openFeedbackModal(topicId: Int)
    fun openLockedContentHint()
    fun openMyTopicItemsList()
    fun openPaywall()
    fun openWinbackOffer()
}
