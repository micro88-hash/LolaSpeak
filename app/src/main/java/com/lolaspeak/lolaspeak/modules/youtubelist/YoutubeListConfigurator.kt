package com.lolaspeak.lolaspeak.modules.youtubelist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity
import com.lolaspeak.lolaspeak.modules.youtubelist.interactor.YoutubeListInteractor
import com.lolaspeak.lolaspeak.modules.youtubelist.networking.YoutubeListNetworking
import com.lolaspeak.lolaspeak.modules.youtubelist.presenter.YoutubeListPresenter
import com.lolaspeak.lolaspeak.modules.youtubelist.router.YoutubeListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object YoutubeListConfigurator {

    fun configure(activity: YoutubeListActivity) {
        val youtubeListRouter = YoutubeListRouter(WeakReference(activity))
        val youtubeListPresenter = YoutubeListPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            YoutubeListInteractor(
                youtubeListPresenter,
                YoutubeListNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics
            ),
            youtubeListRouter
        )
    }
}
