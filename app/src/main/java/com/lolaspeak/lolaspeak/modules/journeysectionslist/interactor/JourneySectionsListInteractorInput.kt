package com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor

import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
interface JourneySectionsListInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestJourneySection(section: JourneySectionsListItem): Unit
}
