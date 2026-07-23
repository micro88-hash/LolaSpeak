package com.lolaspeak.lolaspeak.modules.youtubelist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity
import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import java.lang.ref.WeakReference

class YoutubeListRouter(
    private val activity: WeakReference<YoutubeListActivity>
) : YoutubeListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openYoutubeVideo(youtubeVideo: YoutubeVideo) {
        val intent = Intent(activity.get(), YoutubeVideoActivity::class.java)
        intent.putExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA, youtubeVideo.videoId)
        intent.putExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA, youtubeVideo.image)
        activity.get()?.startActivity(intent)
    }
}
