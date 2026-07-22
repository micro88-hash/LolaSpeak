package com.lolaspeak.lolaspeak.modules.englishlevel.presenter

import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel

interface EnglishLevelPresenterInput {
    fun close()
    fun presentEnglishLevelItems(items: List<EnglishLevelItem>)
    fun presentDetailsScreen(englishLevelDetails: EnglishLevelDetails)
    fun presentActivityResult(selectedEnglishLevel: EnglishLevel)
    fun presentEnglishLevelChangedBroadcast(selectedEnglishLevel: EnglishLevel)
}
