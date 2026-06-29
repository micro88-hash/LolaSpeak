package com.lolaspeak.lolaspeak.modules.freespeaking.presenter

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams
import java.util.List
interface FreeSpeakingPresenterInput {

    fun close(): Unit
    fun presentCategoryItems(items: List<FreeSpeakingCategoryItem>): Unit
    fun presentCategoryTopicItemsList(category: FreeSpeakingCategoryItem): Unit
    fun presentChatPractice(chatId: Int, chatDifficulty: String): Unit
    fun presentFeedbackModal(topicId: Int): Unit
    fun presentFreeSpeakingProgram(): Unit
    fun presentFreeSpeakingTopics(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentLockedContentHint(): Unit
    fun presentMyTopicItemsList(): Unit
    fun presentPaywall(): Unit
    fun presentProgramSections(sections: List<FreeSpeakingProgramSection>, scrollingParams: ProgramSectionsScrollingParams): Unit
    fun presentSelectedTopicItems(topics: List<FreeSpeakingSelectedTopicItem>, currentPosition: Int): Unit
    fun presentStartTopicItemButton(available: Boolean, started: Boolean): Unit
    fun presentWinbackOffer(): Unit
}
