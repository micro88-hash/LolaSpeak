package com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import java.lang.ref.WeakReference

class JourneySectionsListPresenter(
    private val activity: WeakReference<JourneySectionsListActivityInput>
) : JourneySectionsListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentEnglishLevel(currentEnglishLevel: EnglishLevel) {
        activity.get()?.displayEnglishLevel(currentEnglishLevel)
    }

    override fun presentJourneySections(journeySections: List<JourneySectionsListItem>) {
        activity.get()?.displayJourneySections(journeySections)
    }

    override fun presentSelectedSectionResult(selectedSectionId: Int) {
        activity.get()?.displaySelectedSectionResult(selectedSectionId)
    }

    override fun presentFutureContentHint() {
        activity.get()?.displayFutureContentHint()
    }

    override fun presentCurrentSection(currentSectionIndex: Int) {
        activity.get()?.displayCurrentSection(currentSectionIndex)
    }
}
