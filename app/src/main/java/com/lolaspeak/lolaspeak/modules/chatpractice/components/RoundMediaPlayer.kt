package com.lolaspeak.lolaspeak.modules.chatpractice.components

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.content.Context
import android.net.Uri
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import androidx.cardview.widget.CardView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.airbnb.lottie.LottieDrawable
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.RoundMediaPlayerBinding
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.math.roundToInt

class RoundMediaPlayer @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : CardView(context, attrs, defStyleAttr) {

    private val binding: RoundMediaPlayerBinding =
        RoundMediaPlayerBinding.inflate(LayoutInflater.from(context), this)

    private var player: ExoPlayer? = null
    private var onPlayListener: (() -> Unit)? = null
    private var onPauseListener: (() -> Unit)? = null
    private var onCompleteListener: (() -> Unit)? = null
    private var onPositionListener: ((Float) -> Unit)? = null
    private var onClickListener: OnClickListener? = null
    private var currentMediaType = MediaType.VIDEO

    /**
     * Maps the player position to the time line of the subtitles. Offline the video of a partner line is replaced by
     * the on-device voice saying it, which is not as long as the recording the word times were measured on.
     */
    var positionScale = 1f

    init {
        cardElevation = 0f
        radius = UIHelper.dip2px(context, 2000f).toFloat()
        setCardBackgroundColor(0)
        binding.playerTextureView.setOnClickListener {
            val exoPlayer = player
            if (exoPlayer != null && exoPlayer.isPlaying) {
                binding.playerTextureView.performHapticFeedback()
                pause()
            } else {
                onClickListener?.onClick(this)
            }
        }
        binding.playerProgress.indicatorDirection = if (resources.isRtl) CircularProgressIndicator.INDICATOR_DIRECTION_COUNTERCLOCKWISE else CircularProgressIndicator.INDICATOR_DIRECTION_CLOCKWISE
        binding.pauseOverlay.setOnClickListener {
            binding.pauseOverlay.performHapticFeedback()
            play()
        }
        binding.audioAnimation.setDbAnimation("ChatAudioWave.json")
        binding.audioAnimation.repeatMode = LottieDrawable.RESTART
        binding.audioAnimation.repeatCount = LottieDrawable.INFINITE

        if (!isInEditMode) {
            player = ExoPlayer.Builder(context).build().also { exoPlayer ->
                exoPlayer.setVideoTextureView(binding.playerTextureView)
                exoPlayer.addListener(object : Player.Listener {
                    override fun onIsPlayingChanged(isPlaying: Boolean) {
                        if (isPlaying) {
                            if (currentMediaType == MediaType.VIDEO) {
                                binding.coverImage.visibility = GONE
                            }
                            onPlayListener?.invoke()
                            postDelayed({ getCurrentPlayerPosition() }, POLL_INTERVAL_MS)
                        } else {
                            onPauseListener?.invoke()
                        }
                    }

                    override fun onPlaybackStateChanged(playbackState: Int) {
                        if (playbackState != Player.STATE_ENDED) return
                        binding.playerProgress.setProgress(10000, true)
                        postDelayed({
                            binding.audioAnimation.pauseAnimation()
                            binding.audioAnimation.visibility = INVISIBLE
                            binding.playerProgress.gone()
                            binding.playerProgress.progress = 0
                            post { onCompleteListener?.invoke() }
                        }, 400L)
                    }
                })
            }
        }
    }

    override fun setOnClickListener(l: OnClickListener?) {
        onClickListener = l
    }

    fun setOnPlayListener(listener: () -> Unit) {
        onPlayListener = listener
    }

    fun setOnPauseListener(listener: () -> Unit) {
        onPauseListener = listener
    }

    fun setOnCompleteListener(listener: () -> Unit) {
        onCompleteListener = listener
    }

    fun setOnPositionListener(listener: ((Float) -> Unit)?) {
        onPositionListener = listener
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        binding.playerProgress.indicatorSize = w
    }

    fun setCoverImage(cover: String, complete: (() -> Unit)? = null) {
        DownloadImageTask(binding.coverImage).execute(cover, true, complete)
        binding.audioAnimation.visibility = INVISIBLE
        binding.audioAnimation.pauseAnimation()
    }

    fun setAudioCoverImage() {
        binding.coverImage.setImageResource(R.drawable.chat_user_audio_cover)
        binding.audioAnimation.visibility = INVISIBLE
        binding.audioAnimation.pauseAnimation()
    }

    fun setMediaItem(source: String, mediaType: MediaType) {
        currentMediaType = mediaType
        binding.pauseOverlayBackground.visibility =
            if (mediaType == MediaType.AUDIO) GONE else VISIBLE
        val mediaItem = MediaItem.fromUri(Uri.parse(source))
        player?.playWhenReady = false
        player?.setMediaItem(mediaItem)
        player?.prepare()
    }

    fun isPlaying(): Boolean = player?.isPlaying == true

    fun play() {
        val exoPlayer = player ?: return
        if (exoPlayer.isPlaying) return
        if (exoPlayer.playbackState == Player.STATE_ENDED) {
            exoPlayer.seekTo(0)
        }
        exoPlayer.play()
        binding.pauseOverlay.gone()
        binding.playerProgress.visible()
        if (currentMediaType == MediaType.AUDIO) {
            binding.audioAnimation.visibility = VISIBLE
            binding.audioAnimation.playAnimation()
        }
    }

    fun pause() {
        val exoPlayer = player ?: return
        if (!exoPlayer.isPlaying) return
        exoPlayer.pause()
        binding.pauseOverlay.visible()
        binding.audioAnimation.pauseAnimation()
    }

    fun setPlaybackSpeed(speed: Float) {
        player?.setPlaybackSpeed(speed)
    }

    fun showCoverImage() {
        binding.coverImage.visibility = VISIBLE
    }

    fun showPauseOverlay() {
        binding.pauseOverlay.visible()
    }

    fun stop() {
        player?.stop()
        binding.audioAnimation.visibility = INVISIBLE
        binding.audioAnimation.pauseAnimation()
        binding.pauseOverlay.gone()
        binding.playerProgress.gone()
        binding.playerProgress.progress = 0
        showCoverImage()
    }

    private fun getCurrentPlayerPosition() {
        val exoPlayer = player ?: return
        if (!exoPlayer.isPlaying || exoPlayer.duration <= 0) return
        binding.playerProgress.setProgress(
            ((exoPlayer.currentPosition.toFloat() / exoPlayer.duration) * 10000).roundToInt(),
            true,
        )
        onPositionListener?.invoke(exoPlayer.currentPosition / 1000f * positionScale)
        postDelayed({ getCurrentPlayerPosition() }, POLL_INTERVAL_MS)
    }

    enum class MediaType {
        AUDIO,
        VIDEO
    }

    companion object {
        private const val POLL_INTERVAL_MS = 40L
    }
}
