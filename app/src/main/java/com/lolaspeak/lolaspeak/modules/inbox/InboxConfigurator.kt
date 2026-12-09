package com.lolaspeak.lolaspeak.modules.inbox

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity
import com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor
import com.lolaspeak.lolaspeak.modules.inbox.networking.InboxNetworking
import com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenter
import com.lolaspeak.lolaspeak.modules.inbox.router.InboxRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object InboxConfigurator {

    fun configure(activity: InboxActivity) {
        val inboxRouter = InboxRouter(WeakReference(activity))
        val inboxPresenter = InboxPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            InboxInteractor(
                inboxPresenter,
                InboxNetworking(NetworkApi.INSTANCE.service),
                application.localStorage,
                application.mixpanelAnalytics
            ),
            inboxRouter
        )
    }
}
