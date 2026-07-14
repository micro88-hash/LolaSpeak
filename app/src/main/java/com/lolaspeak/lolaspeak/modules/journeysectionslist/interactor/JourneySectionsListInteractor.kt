package com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor

import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import com.lolaspeak.lolaspeak.modules.journeysectionslist.networking.JourneySectionsListNetworkingInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class JourneySectionsListInteractor(
    private val presenter: JourneySectionsListPresenterInput,
    private val journeySectionsListNetworking: JourneySectionsListNetworkingInput,
    private val englishLevelNetworking: EnglishLevelNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
) : JourneySectionsListInteractorInput, CoroutineScope by MainScope() {

    private var fetchItemsJob: Job? = null
    private val user: UserInput = User()

    override fun initialize() {
        mixpanelAnalytics.JOURNEY_VIEW_SECTION_LIST()
        fetchItemsJob?.cancel()
        fetchItemsJob = launch(Dispatchers.IO) {
            val journeySectionsDeferred = async { journeySectionsListNetworking.getJourneySections() }
            val usersLevelDeferred = async { englishLevelNetworking.getUsersLevel() }
            val journeySectionsResponse = journeySectionsDeferred.await()
            val usersLevelResponse = usersLevelDeferred.await()
            val currentEnglishLevel = EnglishLevel.parse(usersLevelResponse?.level)
            if (journeySectionsResponse == null) {
                withContext(Dispatchers.Main) {
                    close()
                }
                return@launch
            }
            val mapped = journeySectionsResponse.journeySections.map { JourneySectionsListItem(it) }
            val firstNonCompletedIndex =
                mapped.indexOfFirst { it.state != JourneySectionsListItem.State.COMPLETED }
            val journeySections = if (firstNonCompletedIndex >= 0) {
                mapped.mapIndexed { index, item ->
                    if (index == firstNonCompletedIndex) {
                        item.copy(state = JourneySectionsListItem.State.CURRENT)
                    } else {
                        item
                    }
                }
            } else {
                mapped
            }
            val currentSectionIndex =
                journeySections.indexOfFirst { it.state == JourneySectionsListItem.State.CURRENT }
            withContext(Dispatchers.Main) {
                presenter.presentEnglishLevel(currentEnglishLevel)
                presenter.presentJourneySections(journeySections)
                presenter.presentCurrentSection(currentSectionIndex)
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun requestJourneySection(section: JourneySectionsListItem) {
        when (section.state) {
            JourneySectionsListItem.State.COMPLETED,
            JourneySectionsListItem.State.CURRENT -> {
                presenter.presentSelectedSectionResult(section.id)
                close()
            }
            JourneySectionsListItem.State.LOCKED -> {
                //presenter.presentFutureContentHint()
                presenter.presentSelectedSectionResult(section.id)
                close()
            }
        }
    }
}
