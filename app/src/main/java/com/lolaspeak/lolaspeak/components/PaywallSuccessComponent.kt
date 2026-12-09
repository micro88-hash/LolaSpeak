package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.net.Uri
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.media3.common.Format
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.databinding.PaywallSuccessLayoutBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory

class PaywallSuccessComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding = PaywallSuccessLayoutBinding.inflate(LayoutInflater.from(context), this, true)
    private var exoPlayer: ExoPlayer? = null
    private var onStartButtonClickListener: (() -> Unit)? = null
    private var onVideoCompletionListener: (() -> Unit)? = null

    init {
        setupListeners()
    }

    private fun setupListeners() {
        binding.startButton.background = BackgroundFactory.primaryButton(context)
        binding.startButton.setOnClickListener { view ->
            view.performHapticFeedback()
            releasePlayer()
            visibility = GONE
            onStartButtonClickListener?.invoke()
        }
    }

    private fun setupExoPlayer(videoUri: Uri) {
        releasePlayer()
        exoPlayer = ExoPlayerFactory.create(context).apply {
            setVideoSurfaceView(binding.successVideoView)
            repeatMode = Player.REPEAT_MODE_OFF
            playWhenReady = true
            addListener(object : Player.Listener {
                @UnstableApi
                override fun onPlaybackStateChanged(playbackState: Int) {
                    when (playbackState) {
                        Player.STATE_READY -> {
                            scaleVideoToFit()
                            binding.successLoader.visibility = GONE
                        }
                        Player.STATE_ENDED -> {
                            visibility = GONE
                            onVideoCompletionListener?.invoke()
                        }
                        else -> {}
                    }
                }

                override fun onPlayerError(error: PlaybackException) {
                    binding.successVideoView.visibility = GONE
                    binding.successLoader.visibility = GONE
                }

                @UnstableApi
                override fun onVideoSizeChanged(videoSize: VideoSize) {
                    scaleVideoToFit()
                }
            })
            setMediaItem(MediaItem.fromUri(videoUri))
            prepare()
        }
    }

    @UnstableApi
    private fun scaleVideoToFit() {
        val player = exoPlayer ?: return
        val videoFormat: Format? = player.videoFormat
        val videoWidth = videoFormat?.width ?: 1080
        val videoHeight = videoFormat?.height ?: 1920
        if (binding.successVideoView.width <= 0 || binding.successVideoView.height <= 0) {
            return
        }
        val aspectRatio = (videoWidth.toFloat() / videoHeight) /
            (binding.successVideoView.width.toFloat() / binding.successVideoView.height)
        if (aspectRatio >= 1f) {
            binding.successVideoView.scaleX = aspectRatio
            binding.successVideoView.scaleY = 1f
        } else {
            binding.successVideoView.scaleX = 1f
            binding.successVideoView.scaleY = 1f / aspectRatio
        }
    }

    private fun releasePlayer() {
        exoPlayer?.let {
            it.stop()
            it.release()
        }
        exoPlayer = null
    }

    fun setOnStartButtonClickListener(listener: () -> Unit) {
        onStartButtonClickListener = listener
    }

    fun setOnVideoCompletionListener(listener: () -> Unit) {
        onVideoCompletionListener = listener
    }

    fun showSuccessScreen(successVideoUrl: String) {
        visibility = VISIBLE
        if (successVideoUrl.isNotEmpty()) {
            binding.successLoaderProgress.isIndeterminate = true
            binding.successLoader.visibility = VISIBLE
            binding.successVideoView.visibility = VISIBLE
            setupExoPlayer(Uri.parse(successVideoUrl))
        } else {
            binding.successLoader.visibility = GONE
            binding.successLoaderProgress.isIndeterminate = false
            binding.successVideoView.visibility = GONE
        }
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        releasePlayer()
    }
}
