package com.lolaspeak.lolaspeak.modules.youtubelist

import android.app.Application
import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity
import com.lolaspeak.lolaspeak.modules.youtubelist.interactor.YoutubeListInteractor
import com.lolaspeak.lolaspeak.modules.youtubelist.networking.YoutubeListNetworking
import com.lolaspeak.lolaspeak.modules.youtubelist.presenter.YoutubeListPresenter
import com.lolaspeak.lolaspeak.modules.youtubelist.router.YoutubeListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object YoutubeListConfigurator {
    private var xi: ,
    private var youtubeListRouter: YoutubeListRouter
    private var youtubeListPresenter: YoutubeListPresenter
    private var application: Application
}
