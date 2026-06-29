package com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import java.util.List
interface FreeSpeakingCategoryPresenterInput {

    fun close(): Unit
    fun presentFeedbackModal(topicId: Int): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentMyTopicsList(items: List<FreeSpeakingCategoryTopicItem>): Unit
    fun presentPaywall(): Unit
    fun presentTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean): Unit
    fun presentTopicsList(categoryImage: String, categoryName: String, items: List<FreeSpeakingCategoryTopicItem>): Unit
    fun presentWinbackOffer(): Unit
}
