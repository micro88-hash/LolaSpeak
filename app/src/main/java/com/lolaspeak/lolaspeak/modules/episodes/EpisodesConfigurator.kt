package com.lolaspeak.lolaspeak.modules.episodes

import android.app.Activity
import android.app.Application
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor
import com.lolaspeak.lolaspeak.modules.episodes.networking.EpisodesNetworking
import com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenter
import com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference
object EpisodesConfigurator {
    private var xi: ,
    private var episodesRouter: EpisodesRouter
    private var episodesPresenter: EpisodesPresenter
    private var application: Application
    private var application2: Application
    fun getCourseId(activity: Activity): Int {
        return activity.getIntent().getIntExtra(EpisodesActivity.COURSE_ID_EXTRA, -1)
    }
}
