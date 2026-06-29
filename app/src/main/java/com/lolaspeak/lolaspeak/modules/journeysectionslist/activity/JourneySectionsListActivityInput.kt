package com.lolaspeak.lolaspeak.modules.journeysectionslist.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import java.util.List
interface JourneySectionsListActivityInput {

    fun close(): Unit
    fun displayCurrentSection(currentSectionIndex: Int): Unit
    fun displayEnglishLevel(currentEnglishLevel: EnglishLevel): Unit
    fun displayFutureContentHint(): Unit
    fun displayJourneySections(journeySections: List<JourneySectionsListItem>): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displaySelectedSectionResult(selectedSectionId: Int): Unit
}
