package com.lolaspeak.lolaspeak.modules.journeysectionslist.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem

interface JourneySectionsListActivityInput {
    fun close()
    fun displayLoaderState(visible: Boolean)
    fun displayEnglishLevel(currentEnglishLevel: EnglishLevel)
    fun displayJourneySections(journeySections: List<JourneySectionsListItem>)
    fun displaySelectedSectionResult(selectedSectionId: Int)
    fun displayFutureContentHint()
    fun displayCurrentSection(currentSectionIndex: Int)
}
