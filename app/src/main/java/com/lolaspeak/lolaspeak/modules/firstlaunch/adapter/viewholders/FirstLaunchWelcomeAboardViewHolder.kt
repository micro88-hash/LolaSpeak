package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.Context
import android.net.Uri
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchWelcomeAboardViewBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem

class FirstLaunchWelcomeAboardViewHolder(
    private val binding: FirstLaunchWelcomeAboardViewBinding,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    private var item: FirstLaunchPageItem? = null
    private var player: ExoPlayer? = null

    init {
        itemView.context?.let { context ->
            val planText = context.getString(R.string.onboarding_welcome_screen_personal_plan)
            binding.titleTextView.text = context.getString(
                R.string.onboarding_welcome_screen_create_plan,
                planText,
            )
        }
    }

    override fun bind(item: FirstLaunchPageItem) {
        super.bind(item)
        this.item = item
        val context = itemView.context ?: return
        player = ExoPlayer.Builder(context).build().apply {
            repeatMode = ExoPlayer.REPEAT_MODE_ONE
            volume = 0f
            setVideoSurfaceView(binding.videoTexture)
            setMediaItem(
                MediaItem.fromUri(
                    Uri.Builder()
                        .scheme("android.resource")
                        .path(R.raw.onboarding_graph.toString())
                        .build(),
                ),
            )
            prepare()
        }
    }

    fun pauseVideo() {
        val exoPlayer = player ?: return
        if (exoPlayer.isPlaying) {
            exoPlayer.pause()
        }
    }

    fun playVideo() {
        if (item == null) return
        player?.play()
    }

    fun releaseResources() {
        player?.clearVideoSurface()
        player?.stop()
        player?.release()
        player = null
    }

    fun updateWelcomeText(name: String) {
        val context = itemView.context ?: return
        if (name.isEmpty()) {
            binding.welcomeTextView.setText(R.string.onboarding_welcome_screen_greetings)
            return
        }
        val text = context.getString(R.string.onboarding_welcome_screen_greetings_with_name, name)
        val spannable = SpannableString(text)
        val start = text.indexOf(name)
        spannable.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(context, R.color.text_label01)),
            start,
            start + name.length,
            SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
        )
        binding.welcomeTextView.setText(spannable, TextView.BufferType.SPANNABLE)
    }
}
