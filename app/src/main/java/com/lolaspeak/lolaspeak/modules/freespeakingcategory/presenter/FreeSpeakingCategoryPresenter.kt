package com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import java.lang.ref.WeakReference
import java.util.List
class FreeSpeakingCategoryPresenter : FreeSpeakingCategoryPresenterInput {
    private var xi: ,
    fun FreeSpeakingCategoryPresenter(activity: WeakReference<FreeSpeakingCategoryActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val freeSpeakingCategoryActivityInput: FreeSpeakingCategoryActivityInput = activity.get()
        if (freeSpeakingCategoryActivityInput != null) {
        freeSpeakingCategoryActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val freeSpeakingCategoryActivityInput: FreeSpeakingCategoryActivityInput = activity.get()
        if (freeSpeakingCategoryActivityInput != null) {
        freeSpeakingCategoryActivityInput.displayLoaderState(visible)
    }
    fun presentTopicsList(categoryImage: String, categoryName: String, items: List<FreeSpeakingCategoryTopicItem>): Unit {
        val freeSpeakingCategoryActivityInput: FreeSpeakingCategoryActivityInput = activity.get()
        if (freeSpeakingCategoryActivityInput != null) {
        freeSpeakingCategoryActivityInput.displayCategoryList(categoryImage, categoryName, items)
    }
    fun presentMyTopicsList(items: List<FreeSpeakingCategoryTopicItem>): Unit {
        val freeSpeakingCategoryActivityInput: FreeSpeakingCategoryActivityInput = activity.get()
        if (freeSpeakingCategoryActivityInput != null) {
        freeSpeakingCategoryActivityInput.displayMyTopicsList(items)
    }
    fun presentTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean): Unit {
        val freeSpeakingCategoryActivityInput: FreeSpeakingCategoryActivityInput = activity.get()
        if (freeSpeakingCategoryActivityInput != null) {
        freeSpeakingCategoryActivityInput.displayTopic(topicId, difficulty, isUserGenerated)
    }
    fun presentFeedbackModal(topicId: Int): Unit {
        val freeSpeakingCategoryActivityInput: FreeSpeakingCategoryActivityInput = activity.get()
        if (freeSpeakingCategoryActivityInput != null) {
        freeSpeakingCategoryActivityInput.displayFeedbackModal(topicId)
    }
    fun presentPaywall(): Unit {
        val freeSpeakingCategoryActivityInput: FreeSpeakingCategoryActivityInput = activity.get()
        if (freeSpeakingCategoryActivityInput != null) {
        freeSpeakingCategoryActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val freeSpeakingCategoryActivityInput: FreeSpeakingCategoryActivityInput = activity.get()
        if (freeSpeakingCategoryActivityInput != null) {
        freeSpeakingCategoryActivityInput.displayWinbackOffer()
    }
}
