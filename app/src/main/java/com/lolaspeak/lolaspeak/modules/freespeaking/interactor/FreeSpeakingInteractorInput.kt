package com.lolaspeak.lolaspeak.modules.freespeaking.interactor

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem
interface FreeSpeakingInteractorInput {

    fun close(): Unit
    fun onResume(): Unit
    fun onSectionSelected(index: Int): Unit
    fun requestCategoryTopicItemsList(item: FreeSpeakingCategoryItem): Unit
    fun requestFreeSpeakingProgram(): Unit
    fun requestFreeSpeakingTopics(): Unit
    fun requestProgramItem(item: FreeSpeakingProgramItem): Unit
    fun setCurrentFreeSpeakingTopic(position: Int): Unit
    fun startSelectedTopicItem(): Unit
}
