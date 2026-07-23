package com.lolaspeak.lolaspeak.modules.youtubevideo.router

import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity
import java.lang.ref.WeakReference

class YoutubeVideoRouter(
    private val activity: WeakReference<YoutubeVideoActivity>
) : YoutubeVideoRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
