package com.lolaspeak.lolaspeak.modules.youtubevideo.router

import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity
import java.lang.ref.WeakReference
class YoutubeVideoRouter : YoutubeVideoRouterInput {
    private var xi: ,
    fun YoutubeVideoRouter(activity: WeakReference<YoutubeVideoActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val youtubeVideoActivity: YoutubeVideoActivity = activity.get()
        if (youtubeVideoActivity != null) {
        youtubeVideoActivity.finish()
    }
}
