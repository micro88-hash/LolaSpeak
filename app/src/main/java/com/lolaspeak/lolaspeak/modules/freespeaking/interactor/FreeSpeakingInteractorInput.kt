package com.lolaspeak.lolaspeak.modules.freespeaking.interactor

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem

interface FreeSpeakingInteractorInput {
    fun close()
    fun onResume()
    fun onSectionSelected(index: Int)
    fun requestCategoryTopicItemsList(item: FreeSpeakingCategoryItem)
    fun requestFreeSpeakingProgram()
    fun requestFreeSpeakingTopics()
    fun requestProgramItem(item: FreeSpeakingProgramItem)
    fun setCurrentFreeSpeakingTopic(position: Int)
    fun startSelectedTopicItem()
}
