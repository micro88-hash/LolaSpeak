package com.lolaspeak.lolaspeak.modules.youtubevideo

import android.app.Application
import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity
import com.lolaspeak.lolaspeak.modules.youtubevideo.interactor.YoutubeVideoInteractor
import com.lolaspeak.lolaspeak.modules.youtubevideo.presenter.YoutubeVideoPresenter
import com.lolaspeak.lolaspeak.modules.youtubevideo.router.YoutubeVideoRouter
import java.lang.ref.WeakReference
object YoutubeVideoConfigurator {
    private var xi: ,
    private var youtubeVideoRouter: YoutubeVideoRouter
    private var youtubeVideoPresenter: YoutubeVideoPresenter
    private var application: Application
    fun getVideoId(activity: YoutubeVideoActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getVideoCover(activity: YoutubeVideoActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
}
