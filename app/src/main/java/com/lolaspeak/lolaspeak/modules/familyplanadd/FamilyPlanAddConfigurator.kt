package com.lolaspeak.lolaspeak.modules.familyplanadd

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity
import com.lolaspeak.lolaspeak.modules.familyplanadd.interactor.FamilyPlanAddInteractor
import com.lolaspeak.lolaspeak.modules.familyplanadd.networking.FamilyPlanAddNetworking
import com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenter
import com.lolaspeak.lolaspeak.modules.familyplanadd.router.FamilyPlanAddRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object FamilyPlanAddConfigurator {

    fun configure(activity: FamilyPlanAddActivity) {
        val familyPlanAddRouter = FamilyPlanAddRouter(WeakReference(activity))
        val familyPlanAddPresenter = FamilyPlanAddPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            FamilyPlanAddInteractor(
                familyPlanAddPresenter,
                FamilyPlanAddNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics
            ),
            familyPlanAddRouter
        )
    }
}
