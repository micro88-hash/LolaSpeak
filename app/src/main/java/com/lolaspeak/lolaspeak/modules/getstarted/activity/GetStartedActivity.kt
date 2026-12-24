package com.lolaspeak.lolaspeak.modules.getstarted.activity

import android.net.Uri
import android.os.Bundle
import android.view.SurfaceView
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.view.isVisible
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGetStartedBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.getstarted.GetStartedConfigurator
import com.lolaspeak.lolaspeak.modules.getstarted.adapters.AppAchievementsAdapter
import com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractorInput
import com.lolaspeak.lolaspeak.modules.getstarted.router.GetStartedRouterInput

class GetStartedActivity : LocalizedActivity(), GetStartedActivityInput {

    private lateinit var interactor: GetStartedInteractorInput
    private lateinit var router: GetStartedRouterInput
    private lateinit var binding: ActivityGetStartedBinding
    private var videoPlayer: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGetStartedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GetStartedConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: GetStartedInteractorInput, router: GetStartedRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.trackCloseClicked()
            interactor.requestOnboardingStart()
        }
        binding.getStartedButton.background = BackgroundFactory.primaryButton(this)
        binding.getStartedButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.trackGetStartedClicked()
            interactor.requestOnboardingStart()
        }
        binding.haveAccountButton.background = BackgroundFactory.secondaryButton(this)
        binding.haveAccountButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestUserLoginModal()
        }
        setupVideoPlayer(binding.backgroundVideoSurfaceView, R.raw.paywall_background_video)
        binding.achievementsPager.offscreenPageLimit = 2
        binding.achievementsPager.adapter = AppAchievementsAdapter(
            listOf(
                R.drawable.average_app_rating,
                R.drawable.amount_of_app_users,
                R.drawable.amount_of_app_ratings
            )
        )
        binding.achievementsPager.currentItem = 1
        binding.achievementsPageIndicator.setupWithViewPager(binding.achievementsPager)
        val tabCount = binding.achievementsPageIndicator.tabCount - 1
        for (i in 1 until tabCount) {
            val size = UIHelper.dip2px(this, 8f)
            val imageView = ImageView(this)
            imageView.layoutParams = ViewGroup.LayoutParams(size, size)
            imageView.setImageResource(R.drawable.tab_selector)
            binding.achievementsPageIndicator.getTabAt(i)?.customView = imageView
        }
        for (touchable in binding.achievementsPageIndicator.touchables) {
            touchable.isClickable = false
        }
    }

    private fun setupVideoPlayer(surfaceView: SurfaceView, videoResource: Int) {
        val mediaItem = MediaItem.fromUri(
            Uri.Builder()
                .scheme("android.resource")
                .path(videoResource.toString())
                .build()
        )
        videoPlayer = ExoPlayer.Builder(this).build()
        videoPlayer?.setVideoSurfaceView(surfaceView)
        videoPlayer?.repeatMode = Player.REPEAT_MODE_ONE
        videoPlayer?.volume = 0f
        videoPlayer?.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                if (isPlaying) {
                    interactor.onVideoIsPlaying()
                }
            }
        })
        videoPlayer?.setMediaItem(mediaItem)
        videoPlayer?.prepare()
        videoPlayer?.play()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displayFirstLaunchLanguage() {
        router.openFirstLaunchLanguage()
    }

    override fun displayUserLoginModal() {
        router.openUserLoginModal()
    }

    override fun displayShortOnboardingActivity(
        isSubscribed: Boolean,
        freeTrialAvailable: Boolean,
        freeTrialDays: Int
    ) {
        router.openShortOnboardingActivity(isSubscribed, freeTrialAvailable, freeTrialDays)
    }

    override fun onResume() {
        super.onResume()
        videoPlayer?.play()
    }

    override fun onPause() {
        super.onPause()
        videoPlayer?.pause()
    }

    override fun onDestroy() {
        super.onDestroy()
        videoPlayer?.release()
        videoPlayer = null
    }
}
