package com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import java.lang.ref.WeakReference

class FreeSpeakingCategoryPresenter(
    private val activity: WeakReference<FreeSpeakingCategoryActivityInput>
) : FreeSpeakingCategoryPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentTopicsList(
        categoryImage: String,
        categoryName: String,
        items: List<FreeSpeakingCategoryTopicItem>
    ) {
        activity.get()?.displayCategoryList(categoryImage, categoryName, items)
    }

    override fun presentMyTopicsList(items: List<FreeSpeakingCategoryTopicItem>) {
        activity.get()?.displayMyTopicsList(items)
    }

    override fun presentTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean) {
        activity.get()?.displayTopic(topicId, difficulty, isUserGenerated)
    }

    override fun presentFeedbackModal(topicId: Int) {
        activity.get()?.displayFeedbackModal(topicId)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }
}
