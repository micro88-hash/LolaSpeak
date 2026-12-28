package com.lolaspeak.lolaspeak.modules.chatpractice.components

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.drawable.ClipDrawable
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.animation.LinearInterpolator
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.GravityCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.bumptech.glide.Glide
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.IntonationPlayerBinding
import kotlin.math.roundToInt
import com.lolaspeak.lolaspeak.services.texttospeech.OfflineAudio
import java.io.File

class IntonationPlayer @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: IntonationPlayerBinding =
        IntonationPlayerBinding.inflate(LayoutInflater.from(context), this)

    private var onAudioPlayListener: (() -> Unit)? = null
    private var audioRequest = 0
    private var player: ExoPlayer? = null
    private var valueAnimator: ValueAnimator? = null
    private val progressHandler = Handler(Looper.getMainLooper())

    init {
        binding.playButton.setOnClickListener { toggleAudio() }
        val styledAttrs = context.obtainStyledAttributes(
            attrs,
            R.styleable.IntonationPlayer,
            defStyleAttr,
            0,
        )
        try {
            binding.progressIndicatorView.background =
                styledAttrs.getDrawable(R.styleable.IntonationPlayer_indicatorDrawable)
        } finally {
            styledAttrs.recycle()
        }
        if (!isInEditMode) {
            player = ExoPlayer.Builder(context).build().also { exoPlayer ->
                exoPlayer.addListener(object : Player.Listener {
                    override fun onIsPlayingChanged(isPlaying: Boolean) {
                        if (isPlaying) {
                            getCurrentPlayerPosition()
                            return
                        }
                        progressHandler.removeCallbacksAndMessages(null)
                        valueAnimator?.cancel()
                        valueAnimator = null
                        binding.playButton.setImageResource(R.drawable.ic_play_intonation)
                        binding.intonationImageProgress.setImageLevel(0)
                        binding.progressIndicatorView.scaleX = 0f
                    }
                })
            }
        }
    }

    private fun getCurrentPlayerPosition() {
        val exoPlayer = player ?: return
        if (!exoPlayer.isPlaying || exoPlayer.duration <= 0 || exoPlayer.currentPosition <= 0) {
            if (exoPlayer.isPlaying) {
                progressHandler.postDelayed({ getCurrentPlayerPosition() }, POLL_INTERVAL_MS)
            }
            return
        }
        if (valueAnimator != null) return
        val remainingDuration = exoPlayer.duration - exoPlayer.currentPosition
        valueAnimator = ValueAnimator.ofFloat(0f, 1f).apply {
            interpolator = LinearInterpolator()
            duration = remainingDuration
            addUpdateListener { animator ->
                val progress = animator.animatedValue as Float
                binding.progressIndicatorView.scaleX = progress
                binding.intonationImageProgress.setImageLevel((progress * 10000f).roundToInt())
            }
            start()
        }
    }

    private fun toggleAudio() {
        if (player?.isPlaying == true) {
            stopAudio()
        } else {
            playAudio()
        }
    }

    private fun playAudio() {
        if (player?.mediaItemCount == 0) return   // offline voice is still being generated
        onAudioPlayListener?.invoke()
        binding.playButton.setImageResource(R.drawable.ic_stop_intonation)
        player?.seekTo(0L)
        player?.play()
    }

    fun stopAudio() {
        player?.pause()
    }

    /**
     * [fallbackText] is what the recording says: offline (the recording is a CDN URL) it is spoken by the
     * on-device voice instead.
     */
    fun setData(audioSource: String, imageSource: String, fallbackText: String? = null) {
        player?.playWhenReady = false
        val request = ++audioRequest
        if (OfflineAudio.replacesSource(audioSource, fallbackText)) {
            player?.clearMediaItems()
            OfflineAudio.speak(context, fallbackText.orEmpty()) { file ->
                if (file != null && request == audioRequest) {
                    player?.setMediaItem(MediaItem.fromUri(Uri.fromFile(File(file))))
                    player?.prepare()
                }
            }
        } else {
            player?.setMediaItem(MediaItem.fromUri(Uri.parse(audioSource)))
            player?.prepare()
        }
        Glide.with(this)
            .load(imageSource.takeUnless { com.lolaspeak.lolaspeak.networking.OfflineMode.isRemoteImage(it) })   // no local file: nothing is requested
            .into(object : CustomTarget<Drawable>() {
                override fun onResourceReady(resource: Drawable, transition: Transition<in Drawable>?) {
                    binding.intonationImage.setImageDrawable(resource)
                    binding.intonationImageProgress.setImageDrawable(
                        ClipDrawable(resource, GravityCompat.START, ClipDrawable.HORIZONTAL),
                    )
                }

                override fun onLoadCleared(placeholder: Drawable?) = Unit
            })
    }

    fun clear() {
        binding.intonationImage.setImageResource(R.color.transparent)
        binding.intonationImageProgress.setImageResource(R.color.transparent)
    }

    fun onAudioPlay(listener: () -> Unit) {
        onAudioPlayListener = listener
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        player?.stop()
        player?.release()
        valueAnimator?.cancel()
        valueAnimator = null
    }

    companion object {
        private const val POLL_INTERVAL_MS = 20L
    }
}
