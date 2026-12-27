package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.animation.Animator
import android.animation.ValueAnimator
import android.graphics.drawable.Drawable
import android.net.Uri
import android.view.View
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.bumptech.glide.Glide
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatVideoLoopItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.networking.OfflineMode

class VideoLoopViewHolder(
    private val binding: ChatVideoLoopItemBinding,
    private val adapter: ChatMessageAdapter,
) : ChatMessageAdapter.ChatItemViewHolder(binding.root) {

    private var item: ChatMessageItem? = null
    private var player: ExoPlayer? = null

    init {
        if (itemView.context != null) {
            binding.continueButton.background =
                BackgroundFactory.primaryButton(itemView.context)
        }
    }

    override fun bind(item: ChatMessageItem) {
        this.item = item
        if (item.autoplay) {
            if (binding.root.context != null) {
                val params = binding.continueButton.layoutParams
                params.height = UIHelper.dip2px(binding.root.context, 56f)
                binding.continueButton.layoutParams = params
            }
            binding.continueButton.visibility = View.VISIBLE
        } else {
            binding.continueButton.visibility = View.GONE
        }
        binding.continueButton.setOnClickListener {
            adapter.onMessagePlaybackCompleted(bindingAdapterPosition)
            binding.continueButton.visibility = View.INVISIBLE
            binding.continueButton.post {
                val animator = ValueAnimator.ofInt(
                    binding.continueButton.measuredHeight,
                    0,
                ).setDuration(200L)
                animator.addUpdateListener { valueAnimator ->
                    val params = binding.continueButton.layoutParams
                    params.height = valueAnimator.animatedValue as Int
                    binding.continueButton.layoutParams = params
                }
                animator.addListener(object : Animator.AnimatorListener {
                    override fun onAnimationStart(animation: Animator) = Unit
                    override fun onAnimationCancel(animation: Animator) = Unit
                    override fun onAnimationRepeat(animation: Animator) = Unit
                    override fun onAnimationEnd(animation: Animator) {
                        binding.continueButton.visibility = View.GONE
                    }
                })
                animator.start()
            }
        }
        Glide.with(binding.coverImage)
            .load(item.coverImage.takeUnless { com.lolaspeak.lolaspeak.networking.OfflineMode.isRemoteImage(it) })   // no local file: nothing is requested
            .into(object : CustomTarget<Drawable>() {
                override fun onResourceReady(
                    resource: Drawable,
                    transition: Transition<in Drawable>?
                ) {
                    val context = binding.coverImage.context
                    if (context != null) {
                        val (width, height) = UIHelper.calculateSizeToFit(
                            UIHelper.dip2px(context, resource.intrinsicWidth.toFloat()),
                            UIHelper.dip2px(context, resource.intrinsicHeight.toFloat()),
                            UIHelper.dip2px(context, 300f),
                            UIHelper.dip2px(context, 425f),
                        )
                        val params = binding.coverImage.layoutParams
                        params.width = width
                        params.height = height
                        binding.coverImage.layoutParams = params
                    }
                    binding.coverImage.setImageDrawable(resource)
                }

                override fun onLoadCleared(placeholder: Drawable?) = Unit
            })
        if (binding.root.context != null) {
            val exoPlayer = ExoPlayer.Builder(binding.root.context).build()
            player = exoPlayer
            exoPlayer.repeatMode = Player.REPEAT_MODE_ONE
            exoPlayer.volume = 0f
            exoPlayer.setVideoTextureView(binding.videoTexture)
        }
    }

    fun pauseVideo() {
        val exoPlayer = player ?: return
        if (exoPlayer.isPlaying) {
            exoPlayer.stop()
        }
    }

    fun playVideo() {
        val currentItem = item ?: return
        if (OfflineMode.isRemoteUrl(currentItem.videoSource)) return   // offline: a CDN video cannot be played
        val mediaItem = MediaItem.fromUri(Uri.parse(currentItem.videoSource))
        player?.setMediaItem(mediaItem)
        player?.prepare()
        player?.play()
    }

    fun releaseResources() {
        binding.coverImage.setImageResource(R.color.transparent)
        player?.clearVideoSurface()
        player?.stop()
        player?.release()
        player = null
    }
}
