package com.lolaspeak.lolaspeak.modules.freespeaking.activity

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams

interface FreeSpeakingActivityInput {
    fun close()
    fun displayCategoryItems(items: List<FreeSpeakingCategoryItem>)
    fun displayCategoryTopicItemsList(category: FreeSpeakingCategoryItem)
    fun displayChatPractice(chatId: Int, chatDifficulty: String)
    fun displayFeedbackModal(topicId: Int)
    fun displayFreeSpeakingProgram()
    fun displayFreeSpeakingTopics()
    fun displayLoaderState(visible: Boolean)
    fun displayLockedContentHint()
    fun displayMyTopicItemsList()
    fun displayPaywall()
    fun displayProgramSections(
        sections: List<FreeSpeakingProgramSection>,
        scrollingParams: ProgramSectionsScrollingParams
    )
    fun displaySelectedTopicItems(topics: List<FreeSpeakingSelectedTopicItem>, currentPosition: Int)
    fun displayStartTopicItemButton(buttonTextKey: Int, available: Boolean)
    fun displayWinbackOffer()
}
