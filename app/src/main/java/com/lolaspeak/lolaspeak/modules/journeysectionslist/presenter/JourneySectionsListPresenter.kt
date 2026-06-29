package com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import java.lang.ref.WeakReference
import java.util.List
class JourneySectionsListPresenter : JourneySectionsListPresenterInput {
    private var xi: ,
    fun JourneySectionsListPresenter(activity: WeakReference<JourneySectionsListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val journeySectionsListActivityInput: JourneySectionsListActivityInput = activity.get()
        if (journeySectionsListActivityInput != null) {
        journeySectionsListActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val journeySectionsListActivityInput: JourneySectionsListActivityInput = activity.get()
        if (journeySectionsListActivityInput != null) {
        journeySectionsListActivityInput.displayLoaderState(visible)
    }
    fun presentEnglishLevel(currentEnglishLevel: EnglishLevel): Unit {
        val journeySectionsListActivityInput: JourneySectionsListActivityInput = activity.get()
        if (journeySectionsListActivityInput != null) {
        journeySectionsListActivityInput.displayEnglishLevel(currentEnglishLevel)
    }
    fun presentJourneySections(journeySections: List<JourneySectionsListItem>): Unit {
        val journeySectionsListActivityInput: JourneySectionsListActivityInput = activity.get()
        if (journeySectionsListActivityInput != null) {
        journeySectionsListActivityInput.displayJourneySections(journeySections)
    }
    fun presentSelectedSectionResult(selectedSectionId: Int): Unit {
        val journeySectionsListActivityInput: JourneySectionsListActivityInput = activity.get()
        if (journeySectionsListActivityInput != null) {
        journeySectionsListActivityInput.displaySelectedSectionResult(selectedSectionId)
    }
    fun presentFutureContentHint(): Unit {
        val journeySectionsListActivityInput: JourneySectionsListActivityInput = activity.get()
        if (journeySectionsListActivityInput != null) {
        journeySectionsListActivityInput.displayFutureContentHint()
    }
    fun presentCurrentSection(currentSectionIndex: Int): Unit {
        val journeySectionsListActivityInput: JourneySectionsListActivityInput = activity.get()
        if (journeySectionsListActivityInput != null) {
        journeySectionsListActivityInput.displayCurrentSection(currentSectionIndex)
    }
}
