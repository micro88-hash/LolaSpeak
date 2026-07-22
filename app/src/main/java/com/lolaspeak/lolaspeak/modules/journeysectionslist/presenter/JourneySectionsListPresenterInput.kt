package com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem

interface JourneySectionsListPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentEnglishLevel(currentEnglishLevel: EnglishLevel)
    fun presentJourneySections(journeySections: List<JourneySectionsListItem>)
    fun presentSelectedSectionResult(selectedSectionId: Int)
    fun presentFutureContentHint()
    fun presentCurrentSection(currentSectionIndex: Int)
}
