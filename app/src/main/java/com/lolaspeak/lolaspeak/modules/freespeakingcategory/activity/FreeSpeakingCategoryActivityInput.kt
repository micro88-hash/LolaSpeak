package com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem

interface FreeSpeakingCategoryActivityInput {

    fun close()

    fun displayLoaderState(visible: Boolean)

    fun displayTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean)

    fun displayFeedbackModal(topicId: Int)

    fun displayPaywall()

    fun displayWinbackOffer()

    fun displayCategoryList(
        categoryImage: String,
        categoryName: String,
        items: List<FreeSpeakingCategoryTopicItem>
    )

    fun displayMyTopicsList(items: List<FreeSpeakingCategoryTopicItem>)
}
