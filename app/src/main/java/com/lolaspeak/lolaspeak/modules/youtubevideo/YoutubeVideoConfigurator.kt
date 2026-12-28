package com.lolaspeak.lolaspeak.modules.youtubevideo

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity
import com.lolaspeak.lolaspeak.modules.youtubevideo.interactor.YoutubeVideoInteractor
import com.lolaspeak.lolaspeak.modules.youtubevideo.presenter.YoutubeVideoPresenter
import com.lolaspeak.lolaspeak.modules.youtubevideo.router.YoutubeVideoRouter
import java.lang.ref.WeakReference

object YoutubeVideoConfigurator {
    fun configure(activity: YoutubeVideoActivity) {
        val youtubeVideoRouter = YoutubeVideoRouter(WeakReference(activity))
        val youtubeVideoPresenter = YoutubeVideoPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            YoutubeVideoInteractor(
                youtubeVideoPresenter,
                application.mixpanelAnalytics,
                getVideoId(activity),
                getVideoCover(activity)
            ),
            youtubeVideoRouter
        )
    }

    private fun getVideoId(activity: YoutubeVideoActivity): String {
        return activity.intent.getStringExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA) ?: ""
    }

    private fun getVideoCover(activity: YoutubeVideoActivity): String {
        return activity.intent.getStringExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA) ?: ""
    }
}
