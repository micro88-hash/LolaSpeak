package com.lolaspeak.lolaspeak.modules.journeysectionslist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity
import com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor
import com.lolaspeak.lolaspeak.modules.journeysectionslist.networking.JourneySectionsListNetworking
import com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenter
import com.lolaspeak.lolaspeak.modules.journeysectionslist.router.JourneySectionsListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object JourneySectionsListConfigurator {

    fun configure(activity: JourneySectionsListActivity) {
        val router = JourneySectionsListRouter(WeakReference(activity))
        val presenter = JourneySectionsListPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = JourneySectionsListInteractor(
            presenter,
            JourneySectionsListNetworking(NetworkApi.INSTANCE.service),
            EnglishLevelNetworking(NetworkApi.INSTANCE.service),
            application.mixpanelAnalytics
        )
        activity.configure(interactor, router)
    }
}
