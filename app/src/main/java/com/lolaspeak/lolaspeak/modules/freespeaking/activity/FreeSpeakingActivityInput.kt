package com.lolaspeak.lolaspeak.modules.freespeaking.activity

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams
import java.util.List
interface FreeSpeakingActivityInput {

    fun close(): Unit
    fun displayCategoryItems(items: List<FreeSpeakingCategoryItem>): Unit
    fun displayCategoryTopicItemsList(category: FreeSpeakingCategoryItem): Unit
    fun displayChatPractice(chatId: Int, chatDifficulty: String): Unit
    fun displayFeedbackModal(topicId: Int): Unit
    fun displayFreeSpeakingProgram(): Unit
    fun displayFreeSpeakingTopics(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayLockedContentHint(): Unit
    fun displayMyTopicItemsList(): Unit
    fun displayPaywall(): Unit
    fun displayProgramSections(sections: List<FreeSpeakingProgramSection>, scrollingParams: ProgramSectionsScrollingParams): Unit
    fun displaySelectedTopicItems(topics: List<FreeSpeakingSelectedTopicItem>, currentPosition: Int): Unit
    fun displayStartTopicItemButton(buttonTextKey: Int, available: Boolean): Unit
    fun displayWinbackOffer(): Unit
}
