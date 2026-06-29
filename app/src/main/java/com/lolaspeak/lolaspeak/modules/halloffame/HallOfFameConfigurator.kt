package com.lolaspeak.lolaspeak.modules.halloffame

import android.app.Application
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity
import com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor
import com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenter
import com.lolaspeak.lolaspeak.modules.halloffame.router.HallOfFameRouter
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object HallOfFameConfigurator {
    private var xi: ,
    private var hallOfFamePresenter: HallOfFamePresenter
    private var hallOfFameRouter: HallOfFameRouter
    private var application: Application
}
