package com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem

interface FreeSpeakingCategoryPresenterInput {

    fun close()

    fun presentLoaderState(visible: Boolean)

    fun presentTopicsList(
        categoryImage: String,
        categoryName: String,
        items: List<FreeSpeakingCategoryTopicItem>
    )

    fun presentMyTopicsList(items: List<FreeSpeakingCategoryTopicItem>)

    fun presentTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean)

    fun presentFeedbackModal(topicId: Int)

    fun presentPaywall()

    fun presentWinbackOffer()
}
