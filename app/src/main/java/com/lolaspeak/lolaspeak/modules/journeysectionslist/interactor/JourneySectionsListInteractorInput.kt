package com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor

import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem

interface JourneySectionsListInteractorInput {
    fun initialize()
    fun close()
    fun requestJourneySection(section: JourneySectionsListItem)
}
