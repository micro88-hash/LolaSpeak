package com.lolaspeak.lolaspeak.modules.freespeakingcategory.router



interface FreeSpeakingCategoryRouterInput {

    fun close(): Unit
    fun openFeedbackModal(topicId: Int): Unit
    fun openPaywall(): Unit
    fun openTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean): Unit
    fun openWinbackOffer(): Unit
}
