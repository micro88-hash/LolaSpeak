package com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
interface FreeSpeakingCategoryInteractorInput {

    fun close(): Unit
    fun onResume(): Unit
    fun requestTopic(item: FreeSpeakingCategoryTopicItem): Unit
}
