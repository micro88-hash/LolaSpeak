package com.lolaspeak.lolaspeak.modules.englishlevel

import android.app.Application
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking
import com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenter
import com.lolaspeak.lolaspeak.modules.englishlevel.router.EnglishLevelRouter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.io.Serializable
import java.lang.ref.WeakReference
object EnglishLevelConfigurator {
    private var xi: ,
    private var englishLevelRouter: EnglishLevelRouter
    private var englishLevelPresenter: EnglishLevelPresenter
    private var application: Application
    fun getCurrentEnglishLevel(activity: EnglishLevelActivity): EnglishLevel {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra(EnglishLevelActivity.CURRENT_ENGLISH_LEVEL_EXTRA)
        if (serializableExtra instanceof EnglishLevel) {
        return (EnglishLevel) serializableExtra
        return null
    }
}
