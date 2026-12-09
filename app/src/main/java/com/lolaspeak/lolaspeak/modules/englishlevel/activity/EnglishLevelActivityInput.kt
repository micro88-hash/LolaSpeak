package com.lolaspeak.lolaspeak.modules.englishlevel.activity

import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel

interface EnglishLevelActivityInput {
    fun close()
    fun displayEnglishLevelItems(items: List<EnglishLevelItem>)
    fun displayDetailsScreen(englishLevelDetails: EnglishLevelDetails)
    fun displayActivityResult(selectedEnglishLevel: EnglishLevel)
    fun displayEnglishLevelChangedBroadcast(selectedEnglishLevel: EnglishLevel)
}
