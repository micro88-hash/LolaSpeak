package com.lolaspeak.lolaspeak.modules.inbox.interactor

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import com.lolaspeak.lolaspeak.modules.inbox.networking.InboxNetworkingInput
import com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.concurrent.CancellationException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class InboxInteractor : InboxInteractorInput, CoroutineScope {
    private var xi: ,
    private val inboxNetworking: InboxNetworkingInput
    private var initializationJob: Job
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: InboxPresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun InboxInteractor(presenter: InboxPresenterInput, inboxNetworking: InboxNetworkingInput, localStorage: LocalStorageInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        inboxNetworking = inboxNetworking
        localStorage = localStorage
        mixpanelAnalytics = mixpanelAnalytics
    }
    fun initialize(): Unit {
        Job launch$default
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, InboxInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun requestInboxTip(item: InboxItem): Unit {
        presenter.presentInboxTip(item.getTipId())
    }
    fun close(): Unit {
        presenter.close()
    }
}
