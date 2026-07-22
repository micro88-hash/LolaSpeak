package com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem

interface FreeSpeakingCategoryInteractorInput {

    fun close()

    fun onResume()

    fun requestTopic(item: FreeSpeakingCategoryTopicItem)
}
