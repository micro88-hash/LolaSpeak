package com.lolaspeak.lolaspeak.modules.languages

import android.app.Application
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking
import com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenter
import com.lolaspeak.lolaspeak.modules.languages.router.LanguagesRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.io.Serializable
import java.lang.ref.WeakReference
object LanguagesConfigurator {
    private var xi: ,
    private var languagesRouter: LanguagesRouter
    private var languagesPresenter: LanguagesPresenter
    private var application: Application
    private var application2: Application
    fun getScreenType(activity: LanguagesActivity): LanguagesScreenType {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra(LanguagesActivity.SCREEN_TYPE_EXTRA)
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType")
        return (LanguagesScreenType) serializableExtra
    }
    fun getShowSkip(activity: LanguagesActivity): Boolean {
        return activity.getIntent().getBooleanExtra(LanguagesActivity.SHOW_SKIP_EXTRA, false)
    }
}
