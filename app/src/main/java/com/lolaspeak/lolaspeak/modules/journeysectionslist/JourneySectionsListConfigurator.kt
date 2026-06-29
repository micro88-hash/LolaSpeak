package com.lolaspeak.lolaspeak.modules.journeysectionslist

import android.app.Application
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity
import com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor
import com.lolaspeak.lolaspeak.modules.journeysectionslist.networking.JourneySectionsListNetworking
import com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenter
import com.lolaspeak.lolaspeak.modules.journeysectionslist.router.JourneySectionsListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object JourneySectionsListConfigurator {
    private var xi: ,
    private var journeySectionsListRouter: JourneySectionsListRouter
    private var journeySectionsListPresenter: JourneySectionsListPresenter
    private var application: Application
}
