package com.lolaspeak.lolaspeak.services.obb

import android.content.Context
import android.net.Uri
import android.util.Log
import android.view.View
import android.widget.ImageView
import androidx.lifecycle.LifecycleCoroutineScope
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.database.BackendDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Episodes play as **audio only**. The soundtrack of every episode is in the OBB (`episode/audio_<id>.m4a`, the
 * practice track with the learner's lines silent, and `episode/native_<id>.m4a`, the same with the lines spoken), built
 * by tools/media/build_episode_audio.py; the DB columns `episode_data_info_info.video` / `nativeVideo` point at them
 * (`file:///android_asset/episode/...`, BackendDatabase migration 20 -> 21).
 *
 * The screens keep their VideoView: it plays an audio-only file like a video (same position, seek, pause and
 * completion callbacks), so the timeline, subtitles, pauses, recording and review mixing work as before. The episode
 * picture is shown in front of it ([showCover]).
 */
object EpisodeMedia {

    private const val TAG = "EpisodeMedia"

    /** True for an episode soundtrack of the OBB. */
    fun isBundled(source: String?): Boolean = ObbAssets.isBundledUri(source)

    /**
     * A playable Uri for [source]: a bundled file is extracted (once) and returned as `file://`; anything else is
     * returned unchanged. Blocking for a bundled file: call it from a background thread. Null when the bundled file is
     * missing.
     */
    fun playableUri(context: Context, source: String): Uri? {
        if (!isBundled(source)) return Uri.parse(source)
        val file = ObbAssets.mediaFile(context, source) ?: return null
        return Uri.fromFile(file)
    }

    /** Resolves [source] off the main thread, then hands the Uri to [play] on the main thread. */
    fun resolveThen(scope: LifecycleCoroutineScope, context: Context, source: String, play: (Uri) -> Unit) {
        val appContext = context.applicationContext
        scope.launch(Dispatchers.IO) {
            val uri = playableUri(appContext, source)
            if (uri == null) {
                Log.e(TAG, "episode audio $source is not in the OBB")
                return@launch
            }
            withContext(Dispatchers.Main) { play(uri) }
        }
    }

    /** True when the prepared media has no picture (the audio-only episodes). */
    fun isAudioOnly(videoWidth: Int, videoHeight: Int): Boolean = videoWidth <= 0 || videoHeight <= 0

    /** Shows the picture of the episode ([episodeId] = episode_info.id) in [cover]. */
    fun showCover(scope: LifecycleCoroutineScope, cover: ImageView, episodeId: Int) {
        cover.visibility = View.VISIBLE
        val appContext = cover.context.applicationContext
        scope.launch(Dispatchers.IO) {
            val picture = runCatching {
                BackendDatabase.getInstance(appContext).speakDataDao().findEpisodeCover(episodeId)
            }.getOrNull()
            withContext(Dispatchers.Main) {
                if (!picture.isNullOrEmpty()) {
                    Glide.with(cover).load(picture).into(cover)
                }
            }
        }
    }
}
