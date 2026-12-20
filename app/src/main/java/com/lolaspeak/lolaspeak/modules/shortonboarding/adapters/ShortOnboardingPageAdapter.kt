package com.lolaspeak.lolaspeak.modules.shortonboarding.adapters

import android.net.Uri
import android.view.LayoutInflater
import android.view.TextureView
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingAiPoweredPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingExerciseYourBrainPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingFreeTrialEnabledPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingGetFeedbackPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingImprovePronunciationPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingLearnNewWordsPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingProgressGrowPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingWhatYouGetPageBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageType

class ShortOnboardingPageAdapter :
    ListAdapter<ShortOnboardingPageItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            ShortOnboardingPageType.AI_POWERED.ordinal -> {
                val binding = ShortOnboardingAiPoweredPageBinding.inflate(inflater, parent, false)
                VideoItemViewHolder(binding.root, binding.edgeToEdgeContentContainer, binding.videoTexture)
            }
            ShortOnboardingPageType.GET_FEEDBACK.ordinal -> {
                val binding = ShortOnboardingGetFeedbackPageBinding.inflate(inflater, parent, false)
                VideoItemViewHolder(binding.root, binding.edgeToEdgeContentContainer, binding.videoTexture)
            }
            ShortOnboardingPageType.LEARN_NEW_WORDS.ordinal -> {
                val binding = ShortOnboardingLearnNewWordsPageBinding.inflate(inflater, parent, false)
                VideoItemViewHolder(binding.root, binding.edgeToEdgeContentContainer, binding.videoTexture)
            }
            ShortOnboardingPageType.IMPROVE_PRONUNCIATION.ordinal -> {
                val binding = ShortOnboardingImprovePronunciationPageBinding.inflate(inflater, parent, false)
                VideoItemViewHolder(binding.root, binding.edgeToEdgeContentContainer, binding.videoTexture)
            }
            ShortOnboardingPageType.PROGRESS_GROW.ordinal -> {
                val binding = ShortOnboardingProgressGrowPageBinding.inflate(inflater, parent, false)
                VideoItemViewHolder(binding.root, binding.edgeToEdgeContentContainer, binding.videoTexture)
            }
            ShortOnboardingPageType.EXERCISE_YOUR_BRAIN.ordinal -> {
                val binding = ShortOnboardingExerciseYourBrainPageBinding.inflate(inflater, parent, false)
                VideoItemViewHolder(binding.root, binding.edgeToEdgeContentContainer, binding.videoTexture)
            }
            ShortOnboardingPageType.WHAT_YOU_GET.ordinal -> {
                WhatYouGetViewHolder(ShortOnboardingWhatYouGetPageBinding.inflate(inflater, parent, false))
            }
            ShortOnboardingPageType.FREE_TRIAL_ENABLED.ordinal -> {
                FreeTrialItemViewHolder(
                    ShortOnboardingFreeTrialEnabledPageBinding.inflate(inflater, parent, false)
                )
            }
            else -> error("viewType $viewType does not satisfy ShortOnboardingPageType enum")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is VideoItemViewHolder -> holder.bind(item)
            is WhatYouGetViewHolder -> holder.bind()
            is FreeTrialItemViewHolder -> holder.bind(item)
        }
    }

    override fun getItemViewType(position: Int): Int = getItem(position).type.ordinal

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        super.onViewRecycled(holder)
        if (holder is VideoItemViewHolder) {
            holder.release()
            videoHolders.remove(holder)
        }
    }

    /*
     * Video playback: only the page on screen plays. ViewPager2 keeps the neighbour pages attached
     * (offscreenPageLimit), and their players stay paused - otherwise several videos decode at the same time,
     * which makes playback stutter or stall (software decoders, e.g. on emulators).
     */

    /** Page that is on screen; its video plays. */
    private var currentPosition = 0

    /** Video pages that exist (attached or kept by the pager). */
    private val videoHolders = LinkedHashSet<VideoItemViewHolder>()

    override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
        super.onViewAttachedToWindow(holder)
        if (holder !is VideoItemViewHolder) return
        videoHolders.add(holder)
        // the first page is attached after it was selected: start it now
        if (holder.bindingAdapterPosition == currentPosition) holder.playFromStart() else holder.pause()
    }

    override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
        super.onViewDetachedFromWindow(holder)
        if (holder is VideoItemViewHolder) holder.pause()
    }

    /** [position] is now on screen: its video starts from the beginning, all others pause. */
    fun showPage(position: Int) {
        currentPosition = position
        videoHolders.forEach { holder ->
            if (holder.bindingAdapterPosition == position) holder.playFromStart() else holder.pause()
        }
    }

    /** Screen hidden (activity paused). */
    fun pausePlayback() = videoHolders.forEach { it.pause() }

    /** Screen visible again: the current page continues where it stopped. */
    fun resumePlayback() = videoHolders.firstOrNull { it.bindingAdapterPosition == currentPosition }?.resume()

    /** Screen closed: frees the players and their decoders. */
    fun releasePlayback() {
        videoHolders.forEach { it.release() }
        videoHolders.clear()
    }

    class VideoItemViewHolder(
        root: View,
        private val edgeToEdgeContentContainer: View,
        private val textureView: TextureView
    ) : RecyclerView.ViewHolder(root) {

        private var player: ExoPlayer? = null
        private var currentVideoResId: Int = -1

        private val loopListener = object : Player.Listener {
            override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
                val exoPlayer = player ?: return
                if (exoPlayer.currentMediaItemIndex == 1) {
                    exoPlayer.repeatMode = Player.REPEAT_MODE_ONE
                }
            }
        }

        init {
            itemView.context?.let { context ->
                val width = context.getFullScreenSize().width.toFloat()
                val height = context.getFullScreenSize().height.toFloat()
                if (width == 0f || height == 0f) {
                    return@let
                }
                val aspect = width / height
                val targetAspect = 0.46666667f
                try {
                    if (aspect > targetAspect) {
                        textureView.scaleX = 1f
                        textureView.scaleY = aspect / targetAspect
                    } else {
                        textureView.scaleX = targetAspect / aspect
                        textureView.scaleY = 1f
                    }
                } catch (_: Exception) {
                }
            }
        }

        fun bind(item: ShortOnboardingPageItem) {
            fun resIdToUri(resId: Int): Uri =
                Uri.Builder().scheme("android.resource").path(resId.toString()).build()

            val context = itemView.context
            val systemInsets = context.getSystemInsets()
            edgeToEdgeContentContainer.setPadding(
                edgeToEdgeContentContainer.paddingLeft,
                systemInsets.top,
                edgeToEdgeContentContainer.paddingRight,
                systemInsets.bottom
            )
            val bgVideoResId = item.type.bgVideoResId
            val loopVideoResId = item.type.loopVideoResId
            if (player == null) {
                player = ExoPlayer.Builder(context).build().apply {
                    repeatMode = Player.REPEAT_MODE_OFF
                    volume = 0f
                    playWhenReady = false
                    setVideoTextureView(textureView)
                    addListener(loopListener)
                }
            }
            if (currentVideoResId != bgVideoResId) {
                player?.let { exoPlayer ->
                    if (loopVideoResId != 0) {
                        exoPlayer.setMediaItems(
                            listOf(
                                MediaItem.fromUri(resIdToUri(bgVideoResId)),
                                MediaItem.fromUri(resIdToUri(loopVideoResId))
                            )
                        )
                    } else {
                        exoPlayer.setMediaItem(MediaItem.fromUri(resIdToUri(bgVideoResId)))
                    }
                    exoPlayer.prepare()
                }
                currentVideoResId = bgVideoResId
            }
        }

        fun seekToStart() {
            player?.let { exoPlayer ->
                if (exoPlayer.mediaItemCount > 1) {
                    exoPlayer.repeatMode = Player.REPEAT_MODE_OFF
                    exoPlayer.seekTo(0, 0L)
                } else {
                    exoPlayer.seekTo(0L)
                }
            }
        }

        private val startRunnable = Runnable { player?.play() }

        /** Starts the page video from its beginning, shortly after the page change (300 ms, as before). */
        fun playFromStart() {
            itemView.removeCallbacks(startRunnable)
            seekToStart()
            itemView.postDelayed(startRunnable, 300L)
        }

        fun resume() {
            itemView.removeCallbacks(startRunnable)
            player?.play()
        }

        fun pause() {
            itemView.removeCallbacks(startRunnable)
            player?.pause()
        }

        fun release() {
            itemView.removeCallbacks(startRunnable)
            player?.release()
            player = null
            currentVideoResId = -1
        }
    }

    class WhatYouGetViewHolder(
        private val binding: ShortOnboardingWhatYouGetPageBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind() {
            val context = itemView.context ?: return
            val systemInsets = context.getSystemInsets()
            binding.edgeToEdgeContentContainer.setPadding(
                binding.edgeToEdgeContentContainer.paddingLeft,
                systemInsets.top,
                binding.edgeToEdgeContentContainer.paddingRight,
                systemInsets.bottom
            )
            binding.whatYouGetPager.offscreenPageLimit = 3
            binding.whatYouGetPager.adapter = WhatYouGetAdapter(listOf(0, 0, 0, 0))
            binding.whatYouGetPager.currentItem = 1
            binding.whatYouGetPageIndicator.removeAllTabs()
            repeat(2) {
                val size = UIHelper.dip2px(context, 8f)
                val imageView = ImageView(context).apply {
                    layoutParams = ViewGroup.LayoutParams(size, size)
                    setImageResource(R.drawable.tab_selector)
                }
                binding.whatYouGetPageIndicator.addTab(
                    binding.whatYouGetPageIndicator.newTab().setCustomView(imageView)
                )
            }
            binding.whatYouGetPager.onIndicatorProgress = { position, positionOffset ->
                if (positionOffset == 0f) {
                    binding.whatYouGetPageIndicator.getTabAt(if (position % 2 == 0) 0 else 1)?.select()
                }
            }
            binding.whatYouGetPageIndicator.touchables.forEach { it.isClickable = false }
        }

        fun startPaging() {
        }
    }

    class FreeTrialItemViewHolder(
        private val binding: ShortOnboardingFreeTrialEnabledPageBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ShortOnboardingPageItem) {
            val context = itemView.context ?: return
            binding.title.text = context.getString(R.string.onboarding_short_trial_is_enabled, item.value)
        }

        fun playAnimation(onComplete: () -> Unit) {
            val context = itemView.context ?: return
            binding.switchContainer.postDelayed({
                val translationX = UIHelper.dip2px(
                    context,
                    if (context.resources.isRtl) -61f else 61f
                ).toFloat()
                binding.switchEnabled.animate().alpha(1f).setDuration(500L).withLayer().start()
                binding.switchDisabled.animate().alpha(0f).setDuration(500L).withLayer().start()
                binding.switchIndicator.animate()
                    .translationX(translationX)
                    .setDuration(500L)
                    .withLayer()
                    .withEndAction {
                        binding.switchContainer.postDelayed({ onComplete() }, 1000L)
                    }
                    .start()
            }, 1000L)
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<ShortOnboardingPageItem>() {
        override fun areItemsTheSame(
            oldItem: ShortOnboardingPageItem,
            newItem: ShortOnboardingPageItem
        ): Boolean = oldItem.type == newItem.type

        override fun areContentsTheSame(
            oldItem: ShortOnboardingPageItem,
            newItem: ShortOnboardingPageItem
        ): Boolean = oldItem == newItem
    }
}
