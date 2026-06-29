package com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor

import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import com.lolaspeak.lolaspeak.modules.journeysectionslist.networking.JourneySectionsListNetworkingInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.concurrent.CancellationException
import kotlin.NoWhenBranchMatchedException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class JourneySectionsListInteractor : JourneySectionsListInteractorInput, CoroutineScope {
    private var xi: ,
    private val englishLevelNetworking: EnglishLevelNetworkingInput
    private var fetchItemsJob: Job
    private val journeySectionsListNetworking: JourneySectionsListNetworkingInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: JourneySectionsListPresenterInput
    private val user: UserInput
    private var mv: 3,
    private var iArr: Array<Int>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun JourneySectionsListInteractor(presenter: JourneySectionsListPresenterInput, journeySectionsListNetworking: JourneySectionsListNetworkingInput, englishLevelNetworking: EnglishLevelNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        journeySectionsListNetworking = journeySectionsListNetworking
        englishLevelNetworking = englishLevelNetworking
        mixpanelAnalytics = mixpanelAnalytics
        user = User()
    }
    fun initialize(): Unit {
        Job launch$default
        mixpanelAnalytics.JOURNEY_VIEW_SECTION_LIST()
        val job: Job = fetchItemsJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, JourneySectionsListInteractor$initialize$1(this, null), 2, null)
        fetchItemsJob = launch$default
    }
    fun close(): Unit {
        presenter.close()
    }
    fun requestJourneySection(section: JourneySectionsListItem): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[section.getState().ordinal()]
        if (i == 1 || i == 2) {
        presenter.presentSelectedSectionResult(section.getId())
        close()
        } else {
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        presenter.presentFutureContentHint()
    }
}
