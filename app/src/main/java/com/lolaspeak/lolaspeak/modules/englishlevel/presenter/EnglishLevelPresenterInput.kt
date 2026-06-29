package com.lolaspeak.lolaspeak.modules.englishlevel.presenter

import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import java.util.List
interface EnglishLevelPresenterInput {

    fun close(): Unit
    fun presentActivityResult(selectedEnglishLevel: EnglishLevel): Unit
    fun presentDetailsScreen(englishLevelDetails: EnglishLevelDetails): Unit
    fun presentEnglishLevelChangedBroadcast(selectedEnglishLevel: EnglishLevel): Unit
    fun presentEnglishLevelItems(items: List<EnglishLevelItem>): Unit
}
