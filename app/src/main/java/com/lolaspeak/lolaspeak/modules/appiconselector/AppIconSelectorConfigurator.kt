package com.lolaspeak.lolaspeak.modules.appiconselector

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment
import com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractor
import com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenter
import com.lolaspeak.lolaspeak.modules.appiconselector.router.AppIconSelectorRouter
import java.lang.ref.WeakReference

object AppIconSelectorConfigurator {

    fun configure(fragment: AppIconSelectorFragment) {
        val activity = fragment.activity ?: return
        val router = AppIconSelectorRouter(WeakReference(fragment))
        val presenter = AppIconSelectorPresenter(WeakReference(fragment))
        val application = activity.application as Application
        val interactor = AppIconSelectorInteractor(
            presenter,
            application.localStorage,
            getLastAvailableIconNumber(fragment),
            application.mixpanelAnalytics
        )
        fragment.configure(interactor, router)
    }

    private fun getLastAvailableIconNumber(fragment: AppIconSelectorFragment): Int {
        val arguments = fragment.arguments
        return if (arguments != null) {
            arguments.getInt(AppIconSelectorFragment.LAST_AVAILABLE_ICON_NUMBER_PARAM)
        } else {
            -1
        }
    }
}
