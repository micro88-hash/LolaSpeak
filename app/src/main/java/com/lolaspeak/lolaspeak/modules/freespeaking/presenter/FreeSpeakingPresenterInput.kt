package com.lolaspeak.lolaspeak.modules.freespeaking.presenter

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams

interface FreeSpeakingPresenterInput {
    fun close()
    fun presentCategoryItems(items: List<FreeSpeakingCategoryItem>)
    fun presentCategoryTopicItemsList(category: FreeSpeakingCategoryItem)
    fun presentChatPractice(chatId: Int, chatDifficulty: String)
    fun presentFeedbackModal(topicId: Int)
    fun presentFreeSpeakingProgram()
    fun presentFreeSpeakingTopics()
    fun presentLoaderState(visible: Boolean)
    fun presentLockedContentHint()
    fun presentMyTopicItemsList()
    fun presentPaywall()
    fun presentProgramSections(
        sections: List<FreeSpeakingProgramSection>,
        scrollingParams: ProgramSectionsScrollingParams
    )
    fun presentSelectedTopicItems(topics: List<FreeSpeakingSelectedTopicItem>, currentPosition: Int)
    fun presentStartTopicItemButton(available: Boolean, started: Boolean)
    fun presentWinbackOffer()
}
