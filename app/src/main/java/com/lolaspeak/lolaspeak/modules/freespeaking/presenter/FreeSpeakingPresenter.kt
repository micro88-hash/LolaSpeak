package com.lolaspeak.lolaspeak.modules.freespeaking.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams
import java.lang.ref.WeakReference

class FreeSpeakingPresenter(
    private val activity: WeakReference<FreeSpeakingActivityInput>
) : FreeSpeakingPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentCategoryItems(items: List<FreeSpeakingCategoryItem>) {
        activity.get()?.displayCategoryItems(items)
    }

    override fun presentCategoryTopicItemsList(category: FreeSpeakingCategoryItem) {
        activity.get()?.displayCategoryTopicItemsList(category)
    }

    override fun presentMyTopicItemsList() {
        activity.get()?.displayMyTopicItemsList()
    }

    override fun presentFeedbackModal(topicId: Int) {
        activity.get()?.displayFeedbackModal(topicId)
    }

    override fun presentStartTopicItemButton(available: Boolean, started: Boolean) {
        val buttonTextKey = if (!available) {
            R.string.screen_journey_unlock
        } else if (started) {
            R.string.common_continue
        } else {
            R.string.personalizing_button_start
        }
        activity.get()?.displayStartTopicItemButton(buttonTextKey, available)
    }

    override fun presentChatPractice(chatId: Int, chatDifficulty: String) {
        activity.get()?.displayChatPractice(chatId, chatDifficulty)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }

    override fun presentSelectedTopicItems(
        topics: List<FreeSpeakingSelectedTopicItem>,
        currentPosition: Int
    ) {
        activity.get()?.displaySelectedTopicItems(topics, currentPosition)
    }

    override fun presentFreeSpeakingProgram() {
        activity.get()?.displayFreeSpeakingProgram()
    }

    override fun presentFreeSpeakingTopics() {
        activity.get()?.displayFreeSpeakingTopics()
    }

    override fun presentProgramSections(
        sections: List<FreeSpeakingProgramSection>,
        scrollingParams: ProgramSectionsScrollingParams
    ) {
        activity.get()?.displayProgramSections(sections, scrollingParams)
    }

    override fun presentLockedContentHint() {
        activity.get()?.displayLockedContentHint()
    }
}
