package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.net.Uri
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import androidx.cardview.widget.CardView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.VideoButtonViewBinding
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory
import androidx.core.net.toUri

class VideoButtonView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : CardView(context, attrs, defStyleAttr), LifecycleEventObserver {

    private val binding = VideoButtonViewBinding.inflate(LayoutInflater.from(context), this, true)
    private val exoPlayer: ExoPlayer
    private var lifecycleOwner: LifecycleOwner? = null
    private var isReleased = false

    init {
        exoPlayer = ExoPlayerFactory.create(context).apply {
            volume = 0f
            repeatMode = ExoPlayer.REPEAT_MODE_ONE
            playWhenReady = true
        }
        clipToOutline = true
        exoPlayer.setVideoTextureView(binding.textureView)
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.VideoButtonView)
        try {
            val fallbackImageResId = typedArray.getResourceId(R.styleable.VideoButtonView_fallbackImageResId, 0)
            if (fallbackImageResId != 0) {
                try {
                    binding.fallbackImageView.setImageResource(fallbackImageResId)
                } catch (e: Exception) {
                    Log.e(TAG, "Error setting up fallback image for resource $fallbackImageResId", e)
                }
            }
            val videoRawResId = typedArray.getResourceId(R.styleable.VideoButtonView_videoRawResId, 0)
            if (videoRawResId != 0) {
                try {
                    val mediaItem = MediaItem.fromUri("android.resource://${context.packageName}/$videoRawResId".toUri())
                    exoPlayer.setMediaItem(mediaItem)
                    exoPlayer.prepare()
                } catch (e: Exception) {
                    Log.e(TAG, "Error setting up video for resource $videoRawResId", e)
                }
            }
            typedArray.getString(R.styleable.VideoButtonView_buttonText)?.takeIf { it.isNotBlank() }?.let {
                binding.textView.text = it
            }
        } finally {
            typedArray.recycle()
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (lifecycleOwner == null) {
            try {
                val owner = context as? LifecycleOwner
                if (owner != null) {
                    setLifecycleOwner(owner)
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error attaching lifecycle observer", e)
            }
        }
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        try {
            lifecycleOwner?.lifecycle?.removeObserver(this)
            exoPlayer.release()
            isReleased = true
        } catch (e: Exception) {
            Log.e(TAG, "Error releasing resources", e)
        }
    }

    override fun onStateChanged(source: LifecycleOwner, event: Lifecycle.Event) {
        if (isReleased) {
            return
        }
        try {
            when (event) {
                Lifecycle.Event.ON_PAUSE -> exoPlayer.pause()
                Lifecycle.Event.ON_RESUME -> exoPlayer.play()
                else -> Unit
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error handling lifecycle event: $event", e)
        }
    }

    fun setLifecycleOwner(owner: LifecycleOwner?) {
        try {
            lifecycleOwner?.lifecycle?.removeObserver(this)
            lifecycleOwner = owner
            owner?.lifecycle?.addObserver(this)
        } catch (e: Exception) {
            Log.e(TAG, "Error setting lifecycle owner", e)
        }
    }

    fun play() {
        if (!isReleased) {
            exoPlayer.play()
        }
    }

    fun pause() {
        if (!isReleased) {
            exoPlayer.pause()
        }
    }

    fun setText(text: CharSequence) {
        binding.textView.text = text
    }

    companion object {
        private const val TAG = "VideoButtonView"
    }
}
