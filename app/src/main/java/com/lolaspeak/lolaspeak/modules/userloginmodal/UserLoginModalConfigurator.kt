package com.lolaspeak.lolaspeak.modules.userloginmodal

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment
import com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor
import com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenter
import com.lolaspeak.lolaspeak.modules.userloginmodal.router.UserLoginModalRouter
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object UserLoginModalConfigurator {
    fun configure(fragment: UserLoginModalFragment) {
        val activity = fragment.activity ?: return
        val application = activity.application as Application
        val router = UserLoginModalRouter(WeakReference(fragment))
        val presenter = UserLoginModalPresenter(WeakReference(fragment))
        val interactor = UserLoginModalInteractor(
            presenter,
            application.localStorage,
            RemoteConfigService()
        )
        fragment.configure(interactor, router)
    }
}
