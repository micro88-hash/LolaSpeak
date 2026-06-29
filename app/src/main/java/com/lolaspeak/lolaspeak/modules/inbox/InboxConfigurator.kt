package com.lolaspeak.lolaspeak.modules.inbox

import android.app.Application
import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity
import com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor
import com.lolaspeak.lolaspeak.modules.inbox.networking.InboxNetworking
import com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenter
import com.lolaspeak.lolaspeak.modules.inbox.router.InboxRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object InboxConfigurator {
    private var xi: ,
    private var inboxRouter: InboxRouter
    private var inboxPresenter: InboxPresenter
    private var application: Application
    private var application2: Application
}
