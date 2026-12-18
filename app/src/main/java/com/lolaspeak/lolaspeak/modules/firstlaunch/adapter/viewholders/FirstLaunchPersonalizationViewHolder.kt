package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.content.Context
import android.net.Uri
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.annotation.StringRes
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.google.android.material.tabs.TabLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.invisible
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchReviewsAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import kotlin.math.roundToInt

class FirstLaunchPersonalizationViewHolder(
    private val binding: FirstLaunchPersonalizationViewBinding,
    private val parentAdapter: FirstLaunchPageAdapter,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    private val player: ExoPlayer
    private var topics: List<Topic>? = null
    private val textColorWhite: Int
    private val textColorRed: Int
    private val textColorGreen: Int
    private val textColorBlue: Int
    private var callback30Percent: (() -> Unit)? = null
    private var callback60Percent: (() -> Unit)? = null
    private var callback73Percent: (() -> Unit)? = null
    private var callback86Percent: (() -> Unit)? = null

    init {
        val context = itemView.context
        textColorWhite = context.getColor(R.color.text_label01)
        textColorRed = context.getColor(R.color.bittersweet)
        textColorGreen = context.getColor(R.color.inchworm)
        textColorBlue = context.getColor(R.color.maya_blue)
        callback30Percent = {
            animatePhaseText(R.string.personalizing_adding_chats, textColorBlue)
        }
        callback60Percent = {
            animatePhaseText(R.string.personalizing_adding_interests, textColorRed)
            animateTopic(topics?.getOrNull(0))
        }
        callback73Percent = {
            animateTopic(topics?.getOrNull(1))
        }
        callback86Percent = {
            animateTopic(topics?.getOrNull(2))
        }
        binding.progressAnimation.setDbAnimation("progressbar_slow.json")
        binding.reviewsPager.pageMargin = UIHelper.dip2px(context, 34f)
        player = ExoPlayer.Builder(context).build().apply {
            setVideoSurfaceView(binding.videoSurfaceView)
            repeatMode = Player.REPEAT_MODE_OFF
            playWhenReady = false
            volume = 0f
            addListener(
                object : Player.Listener {
                    override fun onIsPlayingChanged(isPlaying: Boolean) {
                        if (isPlaying) {
                            binding.progressAnimation.playAnimation()
                            itemView.postDelayed({ updateCurrentPlayerProgress() }, POLL_INTERVAL_MS)
                        } else {
                            binding.progressAnimation.pauseAnimation()
                        }
                    }

                    override fun onPlaybackStateChanged(playbackState: Int) {
                        if (playbackState != Player.STATE_ENDED) return
                        binding.progressTextView.text = "100"
                        binding.creatingProgramTextView.invisible()
                        animatePhaseText(R.string.personalizing_program_created, textColorWhite)
                        binding.topicContainer.animate()
                            .alpha(0f)
                            .setDuration(200L)
                            .withLayer()
                            .withEndAction {
                                binding.topicContainer.visibility = View.GONE
                                binding.reviewsContainer.visibility = View.VISIBLE
                                binding.reviewsPager.translationX = binding.reviewsPager.width.toFloat()
                                binding.reviewsPager.animate()
                                    .translationX(0f)
                                    .setStartDelay(100L)
                                    .setDuration(300L)
                                    .withLayer()
                                    .withEndAction {
                                        binding.reviewsPager.resumeAutoScroll()
                                    }
                                    .start()
                            }
                            .start()
                        parentAdapter.onPersonalizationComplete()
                    }
                },
            )
            setMediaItem(
                MediaItem.fromUri(
                    Uri.Builder()
                        .scheme("android.resource")
                        .path(R.raw.first_launch_personalizing_video.toString())
                        .build(),
                ),
            )
            prepare()
        }
    }

    override fun applyWindowInsets() {
        val context = itemView.context ?: return
        val systemInsets: Insets = context.getSystemInsets()
        binding.controlsContainer.setPadding(
            binding.controlsContainer.paddingLeft,
            systemInsets.top,
            binding.controlsContainer.paddingRight,
            systemInsets.bottom,
        )
    }

    override fun bind(item: FirstLaunchPageItem) {
        super.bind(item)
        binding.reviewsPager.offscreenPageLimit = item.items.size + 1
        binding.reviewsPager.adapter = FirstLaunchReviewsAdapter(item.items)
        binding.reviewsPager.currentItem = 1
        binding.reviewsPager.pauseAutoScroll()
        val context = itemView.context ?: return
        binding.reviewsPageIndicator.setupWithViewPager(binding.reviewsPager)
        val tabCount = binding.reviewsPageIndicator.tabCount - 1
        for (i in 1 until tabCount) {
            val size = UIHelper.dip2px(context, 8f)
            val dot = ImageView(context).apply {
                layoutParams = ViewGroup.LayoutParams(size, size)
                setImageResource(R.drawable.tab_selector)
            }
            binding.reviewsPageIndicator.getTabAt(i)?.customView = dot
        }
        binding.reviewsPageIndicator.touchables.forEach { it.isClickable = false }
    }

    fun startPersonalizing(topics: List<Topic>) {
        this.topics = topics
        val width = binding.videoSurfaceView.width
        val height = binding.videoSurfaceView.height
        if (width > 0 && height > 0) {
            val scale = 0.46182266f / (width.toFloat() / height.toFloat())
            if (scale >= 1f) {
                binding.videoSurfaceView.scaleX = scale
            } else {
                binding.videoSurfaceView.scaleY = 1f / scale
            }
        }
        itemView.postDelayed({
            player.play()
            animatePhaseText(R.string.personalizing_choosing_episodes, textColorGreen)
        }, 300L)
    }

    private fun animatePhaseText(@StringRes textRes: Int, color: Int) {
        binding.phaseTextView.alpha = 0f
        binding.phaseTextView.scaleX = 0.8f
        binding.phaseTextView.scaleY = 0.8f
        binding.phaseTextView.setText(textRes)
        binding.phaseTextView.setTextColor(color)
        binding.phaseTextView.animate()
            .setDuration(300L)
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .withLayer()
            .start()
    }

    private fun animateTopic(topic: Topic?) {
        if (topic == null) return
        binding.topicContainer.animate()
            .alpha(0f)
            .setDuration(200L)
            .withLayer()
            .withEndAction {
                DownloadImageTask(binding.topicImage).execute(topic.coverImage)
                binding.topicContainer.visibility = View.VISIBLE
                binding.topicTitle.text = topic.title
                binding.topicCardView.scaleX = 0.7f
                binding.topicCardView.scaleY = 0.7f
                binding.topicCardView.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(200L)
                    .withLayer()
                    .start()
                binding.topicContainer.animate()
                    .alpha(1f)
                    .setDuration(200L)
                    .withLayer()
                    .start()
            }
            .start()
    }

    private fun updateCurrentPlayerProgress() {
        if (!player.isPlaying || player.duration <= 0) return
        val percent = ((player.currentPosition.toDouble() / player.duration) * 100).roundToInt()
        binding.progressTextView.text = percent.toString()
        when {
            percent >= 85 -> {
                callback86Percent?.invoke()
                callback86Percent = null
            }
            percent >= 72 -> {
                callback73Percent?.invoke()
                callback73Percent = null
            }
            percent >= 59 -> {
                callback60Percent?.invoke()
                callback60Percent = null
            }
            percent >= 29 -> {
                callback30Percent?.invoke()
                callback30Percent = null
            }
        }
        itemView.postDelayed({ updateCurrentPlayerProgress() }, POLL_INTERVAL_MS)
    }

    private companion object {
        private const val POLL_INTERVAL_MS = 40L
    }
}
