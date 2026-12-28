package com.lolaspeak.lolaspeak.modules.youtubevideo.activity

import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityYoutubeVideoBinding
import com.lolaspeak.lolaspeak.modules.youtubevideo.YoutubeVideoConfigurator
import com.lolaspeak.lolaspeak.modules.youtubevideo.interactor.YoutubeVideoInteractorInput
import com.lolaspeak.lolaspeak.modules.youtubevideo.router.YoutubeVideoRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

class YoutubeVideoActivity : LocalizedActivity(), YoutubeVideoActivityInput {

    private lateinit var interactor: YoutubeVideoInteractorInput
    private lateinit var router: YoutubeVideoRouterInput
    private lateinit var binding: ActivityYoutubeVideoBinding
    private var youTubePlayerView: YouTubePlayerView? = null
    private var closeButton: ImageButton? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityYoutubeVideoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        YoutubeVideoConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: YoutubeVideoInteractorInput, router: YoutubeVideoRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        closeButton = binding.closeButton
        closeButton!!.setOnClickListener {
            interactor.close()
        }
        youTubePlayerView = binding.youtubePlayerView
        lifecycle.addObserver(youTubePlayerView!!)
        val orientation = resources.configuration.orientation
        updateUIByOrientation(orientation)
    }

    private fun updateUIByOrientation(orientation: Int) {
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        when (orientation) {
            Configuration.ORIENTATION_LANDSCAPE -> {
                closeButton?.visibility = View.GONE
                youTubePlayerView?.matchParent()
                insetsController.hide(WindowInsetsCompat.Type.statusBars())
                insetsController.hide(WindowInsetsCompat.Type.navigationBars())
            }
            Configuration.ORIENTATION_PORTRAIT -> {
                closeButton?.visibility = View.VISIBLE
                youTubePlayerView?.wrapContent()
                insetsController.show(WindowInsetsCompat.Type.statusBars())
                insetsController.show(WindowInsetsCompat.Type.navigationBars())
            }
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        updateUIByOrientation(newConfig.orientation)
    }

    override fun close() {
        router.close()
    }

    override fun displayVideo(videoId: String, videoCover: String) {
        DownloadImageTask(binding.videoCoverImage).execute(videoCover, false)
        youTubePlayerView?.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
            override fun onReady(youTubePlayer: YouTubePlayer) {
                youTubePlayer.loadVideo(videoId, 0f)
            }

            override fun onStateChange(
                youTubePlayer: YouTubePlayer,
                state: PlayerConstants.PlayerState
            ) {
                super.onStateChange(youTubePlayer, state)
                if (state == PlayerConstants.PlayerState.PLAYING) {
                    binding.loader.visibility = View.GONE
                    youTubePlayerView?.visibility = View.VISIBLE
                }
            }
        })
    }

    companion object {
        const val VIDEO_ID_EXTRA = "VIDEO_ID_EXTRA"
        const val VIDEO_COVER_EXTRA = "VIDEO_COVER_EXTRA"
    }
}
