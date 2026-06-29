package com.lolaspeak.lolaspeak.modules.youtubelist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity
import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import java.lang.ref.WeakReference
class YoutubeListRouter : YoutubeListRouterInput {
    private var xi: ,
    fun YoutubeListRouter(activity: WeakReference<YoutubeListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val youtubeListActivity: YoutubeListActivity = activity.get()
        if (youtubeListActivity != null) {
        youtubeListActivity.finish()
    }
    fun openYoutubeVideo(youtubeVideo: YoutubeVideo): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) YoutubeVideoActivity.class)
        intent.putExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA, youtubeVideo.getVideoId())
        intent.putExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA, youtubeVideo.getImage())
        val youtubeListActivity: YoutubeListActivity = activity.get()
        if (youtubeListActivity != null) {
        youtubeListActivity.startActivity(intent)
    }
}
