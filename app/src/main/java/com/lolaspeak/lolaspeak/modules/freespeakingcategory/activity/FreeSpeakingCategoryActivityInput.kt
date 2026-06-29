package com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import java.util.List
interface FreeSpeakingCategoryActivityInput {

    fun close(): Unit
    fun displayCategoryList(categoryImage: String, categoryName: String, items: List<FreeSpeakingCategoryTopicItem>): Unit
    fun displayFeedbackModal(topicId: Int): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayMyTopicsList(items: List<FreeSpeakingCategoryTopicItem>): Unit
    fun displayPaywall(): Unit
    fun displayTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean): Unit
    fun displayWinbackOffer(): Unit
}
