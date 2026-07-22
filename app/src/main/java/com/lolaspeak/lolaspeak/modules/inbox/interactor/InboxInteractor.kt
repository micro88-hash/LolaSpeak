package com.lolaspeak.lolaspeak.modules.inbox.interactor

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import com.lolaspeak.lolaspeak.modules.inbox.networking.InboxNetworkingInput
import com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class InboxInteractor(
    private val presenter: InboxPresenterInput,
    private val inboxNetworking: InboxNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : InboxInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null

    override fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val inboxResponseData = inboxNetworking.fetchInboxData()
            if (inboxResponseData != null) {
                val inboxItems = inboxResponseData.data.map { preview ->
                    InboxItem(
                        tipId = preview.id,
                        title = preview.name,
                        description = preview.description ?: "",
                        imageUrl = preview.cover ?: "",
                        isViewed = preview.viewed
                    )
                }
                withContext(Dispatchers.Main) {
                    presenter.presentInboxItems(inboxItems)
                }
            }
            withContext(Dispatchers.Main) {
                presenter.hideLoader()
            }
        }
    }

    override fun requestInboxTip(item: InboxItem) {
        presenter.presentInboxTip(item.tipId)
    }

    override fun close() {
        presenter.close()
    }
}
