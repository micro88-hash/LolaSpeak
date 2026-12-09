package com.lolaspeak.lolaspeak.modules.halloffame

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity
import com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor
import com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenter
import com.lolaspeak.lolaspeak.modules.halloffame.router.HallOfFameRouter
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object HallOfFameConfigurator {

    fun configure(activity: HallOfFameActivity) {
        val presenter = HallOfFamePresenter(WeakReference(activity))
        val router = HallOfFameRouter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = HallOfFameInteractor(
            presenter,
            ProfileNetworking(NetworkApi.INSTANCE.service),
            application.mixpanelAnalytics
        )
        activity.configure(interactor, router)
    }
}
