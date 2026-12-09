package com.lolaspeak.lolaspeak.modules.changelanguage

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity
import com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor
import com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenter
import com.lolaspeak.lolaspeak.modules.changelanguage.router.ChangeLanguageRouter
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object ChangeLanguageConfigurator {
    fun configure(activity: ChangeLanguageActivity) {
        val changeLanguageRouter = ChangeLanguageRouter(WeakReference(activity))
        val changeLanguagePresenter = ChangeLanguagePresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            ChangeLanguageInteractor(
                changeLanguagePresenter,
                LanguagesNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                application.localStorage
            ),
            changeLanguageRouter
        )
    }
}
