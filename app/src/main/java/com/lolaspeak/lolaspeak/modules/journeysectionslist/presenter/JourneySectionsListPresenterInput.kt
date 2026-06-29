package com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import java.util.List
interface JourneySectionsListPresenterInput {

    fun close(): Unit
    fun presentCurrentSection(currentSectionIndex: Int): Unit
    fun presentEnglishLevel(currentEnglishLevel: EnglishLevel): Unit
    fun presentFutureContentHint(): Unit
    fun presentJourneySections(journeySections: List<JourneySectionsListItem>): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentSelectedSectionResult(selectedSectionId: Int): Unit
}
