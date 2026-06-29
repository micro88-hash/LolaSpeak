package com.lolaspeak.lolaspeak.modules.familyplanadd

import android.app.Application
import com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity
import com.lolaspeak.lolaspeak.modules.familyplanadd.interactor.FamilyPlanAddInteractor
import com.lolaspeak.lolaspeak.modules.familyplanadd.networking.FamilyPlanAddNetworking
import com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenter
import com.lolaspeak.lolaspeak.modules.familyplanadd.router.FamilyPlanAddRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object FamilyPlanAddConfigurator {
    private var xi: ,
    private var familyPlanAddRouter: FamilyPlanAddRouter
    private var familyPlanAddPresenter: FamilyPlanAddPresenter
    private var application: Application
}
