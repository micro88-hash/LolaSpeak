package com.lolaspeak.lolaspeak.modules.appiconselector

import android.app.Application
import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment
import com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractor
import com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenter
import com.lolaspeak.lolaspeak.modules.appiconselector.router.AppIconSelectorRouter
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
object AppIconSelectorConfigurator {
    private var xi: ,
    private var activity: FragmentActivity
    private var appIconSelectorRouter: AppIconSelectorRouter
    private var appIconSelectorPresenter: AppIconSelectorPresenter
    private var application: Application
    private var application2: Application
    fun getLastAvailableIconNumber(fragment: AppIconSelectorFragment): Int {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return arguments.getInt(AppIconSelectorFragment.LAST_AVAILABLE_ICON_NUMBER_PARAM)
        return -1
    }
}
