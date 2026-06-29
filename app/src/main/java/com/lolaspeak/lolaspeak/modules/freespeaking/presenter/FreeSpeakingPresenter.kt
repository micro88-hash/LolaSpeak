package com.lolaspeak.lolaspeak.modules.freespeaking.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams
import java.lang.ref.WeakReference
import java.util.List
class FreeSpeakingPresenter : FreeSpeakingPresenterInput {
    private var k: ,
    fun FreeSpeakingPresenter(activity: WeakReference<FreeSpeakingActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayLoaderState(visible)
    }
    fun presentCategoryItems(items: List<FreeSpeakingCategoryItem>): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayCategoryItems(items)
    }
    fun presentCategoryTopicItemsList(category: FreeSpeakingCategoryItem): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayCategoryTopicItemsList(category)
    }
    fun presentMyTopicItemsList(): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayMyTopicItemsList()
    }
    fun presentFeedbackModal(topicId: Int): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayFeedbackModal(topicId)
    }
    fun presentStartTopicItemButton(available: Boolean, started: Boolean): Unit {
        int i
        if (!available) {
        i = R.string.screen_journey_unlock
        } else if (started) {
        i = R.string.common_continue
        } else {
        i = R.string.personalizing_button_start
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayStartTopicItemButton(i, available)
    }
    fun presentChatPractice(chatId: Int, chatDifficulty: String): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayChatPractice(chatId, chatDifficulty)
    }
    fun presentPaywall(): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayWinbackOffer()
    }
    fun presentSelectedTopicItems(topics: List<FreeSpeakingSelectedTopicItem>, currentPosition: Int): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displaySelectedTopicItems(topics, currentPosition)
    }
    fun presentFreeSpeakingProgram(): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayFreeSpeakingProgram()
    }
    fun presentFreeSpeakingTopics(): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayFreeSpeakingTopics()
    }
    fun presentProgramSections(sections: List<FreeSpeakingProgramSection>, scrollingParams: ProgramSectionsScrollingParams): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayProgramSections(sections, scrollingParams)
    }
    fun presentLockedContentHint(): Unit {
        val freeSpeakingActivityInput: FreeSpeakingActivityInput = activity.get()
        if (freeSpeakingActivityInput != null) {
        freeSpeakingActivityInput.displayLockedContentHint()
    }
}
