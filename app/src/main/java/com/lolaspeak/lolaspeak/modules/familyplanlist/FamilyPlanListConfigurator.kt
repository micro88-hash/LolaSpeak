package com.lolaspeak.lolaspeak.modules.familyplanlist

import android.app.Application
import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity
import com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworking
import com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenter
import com.lolaspeak.lolaspeak.modules.familyplanlist.router.FamilyPlanListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object FamilyPlanListConfigurator {
    private var xi: ,
    private var familyPlanListRouter: FamilyPlanListRouter
    private var familyPlanListPresenter: FamilyPlanListPresenter
    private var application: Application
}
