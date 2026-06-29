package com.lolaspeak.lolaspeak.modules.changelanguage

import android.app.Application
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity
import com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor
import com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenter
import com.lolaspeak.lolaspeak.modules.changelanguage.router.ChangeLanguageRouter
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object ChangeLanguageConfigurator {
    private var xi: ,
    private var changeLanguageRouter: ChangeLanguageRouter
    private var changeLanguagePresenter: ChangeLanguagePresenter
    private var application: Application
    private var application2: Application
}
