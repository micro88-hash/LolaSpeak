package com.lolaspeak.lolaspeak.modules.familyplanlist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity
import com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworking
import com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenter
import com.lolaspeak.lolaspeak.modules.familyplanlist.router.FamilyPlanListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object FamilyPlanListConfigurator {

    fun configure(activity: FamilyPlanListActivity) {
        val familyPlanListRouter = FamilyPlanListRouter(WeakReference(activity))
        val familyPlanListPresenter = FamilyPlanListPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            FamilyPlanListInteractor(
                familyPlanListPresenter,
                FamilyPlanListNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics
            ),
            familyPlanListRouter
        )
    }
}
