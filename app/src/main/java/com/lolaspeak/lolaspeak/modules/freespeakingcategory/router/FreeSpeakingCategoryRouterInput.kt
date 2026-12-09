package com.lolaspeak.lolaspeak.modules.freespeakingcategory.router

interface FreeSpeakingCategoryRouterInput {

    fun close()

    fun openTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean)

    fun openFeedbackModal(topicId: Int)

    fun openPaywall()

    fun openWinbackOffer()
}
