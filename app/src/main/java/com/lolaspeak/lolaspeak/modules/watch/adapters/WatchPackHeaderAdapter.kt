package com.lolaspeak.lolaspeak.modules.watch.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.children
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.ViewPager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.RecommendedWatchVideoItemBinding
import com.lolaspeak.lolaspeak.databinding.WatchRecyclerHeaderBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import kotlin.math.roundToInt
import androidx.core.net.toUri

class WatchPackHeaderAdapter(
    private val context: Context?,
    private val onStartClicked: (RecommendedWatchVideo) -> Unit,
    private val onProfileClicked: () -> Unit,
    private val onPaywallBadgeClicked: () -> Unit,
    private val onGiftBadgeClicked: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>(), BadgesAwareComponent {

    private var headerBinding: WatchRecyclerHeaderBinding? = null
    private var recommendedVideosAdapter: RecommendedVideosAdapter? = null
    private var player: ExoPlayer? = null

    init {
        if (context != null) {
            player = ExoPlayer.Builder(context).build().apply {
                repeatMode = Player.REPEAT_MODE_ONE
                volume = 0f
                addListener(object : Player.Listener {
                    override fun onIsPlayingChanged(isPlaying: Boolean) {
                        if (!isPlaying) return
                        val pager = headerBinding?.recommendedVideosPager ?: return
                        val view = pager.children
                            .sortedBy { it.x }
                            .toList()
                            .getOrNull(pager.currentItem) ?: return
                        RecommendedWatchVideoItemBinding.bind(view).videoTexture.visibility =
                            View.VISIBLE
                    }
                })
            }
        }
    }

    fun setRecommendedVideos(recommendedVideos: List<RecommendedWatchVideo>) {
        if (recommendedVideosAdapter?.itemList == recommendedVideos) return

        headerBinding?.recommendedVideosPager?.offscreenPageLimit = recommendedVideos.size + 1
        recommendedVideosAdapter?.itemList = recommendedVideos

        val pager = headerBinding?.recommendedVideosPager
        if (pager != null && pager.currentItem == 0) {
            pager.currentItem = 1
        }
        pager?.post {
            stopVideo()
            resumeCurrentVideo()
        }
        val tabLayout = headerBinding?.tabLayout ?: return
        val ctx = context ?: return
        val tabCount = tabLayout.tabCount - 1
        for (i in 1 until tabCount) {
            val recommendedWatchVideo = recommendedVideos.getOrNull(i - 1) ?: continue
            val size = UIHelper.dip2px(ctx, 12f)
            val imageView = ImageView(ctx)
            imageView.layoutParams = ViewGroup.LayoutParams(size, size)
            imageView.setImageResource(
                if (recommendedWatchVideo.viewed) {
                    R.drawable.recommended_video_completed_selector
                } else {
                    R.drawable.recommended_video_incompleted_selector
                }
            )
            tabLayout.getTabAt(i)?.customView = imageView
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WatchRecyclerHeaderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WatchHeaderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
    }

    override fun getItemCount(): Int = 1

    fun onPause() {
        stopVideo()
    }

    fun onResume() {
        resumeCurrentVideo()
    }

    private fun stopVideo() {
        player?.clearVideoSurface()
        player?.stop()
        headerBinding?.recommendedVideosPager?.children?.forEach { child ->
            RecommendedWatchVideoItemBinding.bind(child).videoTexture.visibility = View.GONE
        }
    }

    private fun resumeCurrentVideo() {
        val pager = headerBinding?.recommendedVideosPager ?: return
        val view = pager.children.sortedBy { it.x }.toList().getOrNull(pager.currentItem)
        val recommendedWatchVideo =
            recommendedVideosAdapter?.itemList?.getOrNull(pager.currentItem - 1)
        val coverVideo = recommendedWatchVideo?.coverVideo
        if (view == null || recommendedWatchVideo == null || coverVideo.isNullOrEmpty()) {
            return
        }
        player?.setVideoTextureView(RecommendedWatchVideoItemBinding.bind(view).videoTexture)
        player?.setMediaItem(MediaItem.fromUri(coverVideo.toUri()))
        player?.prepare()
        player?.play()
    }

    fun releasePlayer() {
        player?.stop()
        player?.release()
        player = null
    }

    override fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    ) {
        val binding = headerBinding ?: return
        if (context != null) {
            val container = binding.recommendedVideosContainer
            val params = container.layoutParams as ViewGroup.MarginLayoutParams
            params.topMargin = -context.getSystemInsets().top
            container.layoutParams = params
        }
        binding.paywallBadge.visibility = View.VISIBLE
        binding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount)
    }

    override fun updatePaywallBadgeTimer(
        hours: String,
        minutes: String,
        seconds: String,
        warning: Boolean
    ) {
        headerBinding?.paywallBadge?.updateTimer(hours, minutes, seconds, warning)
    }

    override fun hidePaywallBadge() {
        val binding = headerBinding ?: return
        if (context != null) {
            val container = binding.recommendedVideosContainer
            val params = container.layoutParams as ViewGroup.MarginLayoutParams
            params.topMargin = UIHelper.dip2px(context, -80f)
            container.layoutParams = params
        }
        binding.paywallBadge.visibility = View.GONE
        binding.paywallBadge.setData(PaywallType.NONE)
    }

    override fun showGiftBadge(image: String, text: String) {
        val binding = headerBinding ?: return
        binding.giftBadge.visibility = View.VISIBLE
        binding.giftBadge.setData(image, text)
    }

    override fun hideGiftBadge() {
        headerBinding?.giftBadge?.visibility = View.GONE
    }

    private inner class WatchHeaderViewHolder(
        binding: WatchRecyclerHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (context != null) {
                headerBinding = binding
                ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
                    val systemBars = insets.getInsets(
                        WindowInsetsCompat.Type.systemBars() or
                            WindowInsetsCompat.Type.displayCutout()
                    )
                    v.setPadding(
                        v.paddingLeft,
                        systemBars.top,
                        v.paddingRight,
                        v.paddingBottom
                    )
                    insets
                }
                binding.paywallBadge.setOnClickListener {
                    it.performHapticFeedback()
                    onPaywallBadgeClicked()
                }
                binding.giftBadge.setOnClickListener {
                    it.performHapticFeedback()
                    onGiftBadgeClicked()
                }
                binding.profileButton.setOnClickListener {
                    it.performHapticFeedback()
                    onProfileClicked()
                }
                val container = binding.recommendedVideosContainer
                val params = container.layoutParams as ConstraintLayout.LayoutParams
                params.height = (context.getFullScreenSize().width * 1.25).roundToInt()
                container.layoutParams = params
                binding.recommendedVideosPager.addOnPageChangeListener(
                    object : ViewPager.OnPageChangeListener {
                        private var isFirstLoad = true

                        override fun onPageScrollStateChanged(state: Int) {
                        }

                        override fun onPageScrolled(
                            position: Int,
                            positionOffset: Float,
                            positionOffsetPixels: Int
                        ) {
                        }

                        override fun onPageSelected(position: Int) {
                            if (!isFirstLoad) {
                                binding.recommendedVideosPager.performHapticFeedback()
                            } else {
                                isFirstLoad = false
                            }
                            stopVideo()
                            resumeCurrentVideo()
                        }
                    }
                )
                recommendedVideosAdapter = RecommendedVideosAdapter(emptyList()) { video ->
                    binding.recommendedVideosPager.performHapticFeedback()
                    onStartClicked(video)
                }
                binding.recommendedVideosPager.adapter = recommendedVideosAdapter
                binding.tabLayout.setupWithViewPager(binding.recommendedVideosPager)
            }
        }
    }
}
