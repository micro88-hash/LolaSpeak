package com.lolaspeak.lolaspeak.modules.review.activity

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Spannable
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.tabs.TabLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityReviewBinding
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding
import com.lolaspeak.lolaspeak.databinding.TabLayoutBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.review.ReviewConfiguration
import com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
import com.lolaspeak.lolaspeak.modules.review.router.ReviewRouterInput
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.services.obb.EpisodeMedia
import java.io.File

class ReviewActivity :
    LocalizedActivity(),
    ReviewActivityInput,
    MediaPlayer.OnPreparedListener,
    MediaPlayer.OnCompletionListener,
    MediaPlayer.OnSeekCompleteListener,
    TabLayout.OnTabSelectedListener,
    SeekBar.OnSeekBarChangeListener {

    private lateinit var interactor: ReviewInteractorInput
    private lateinit var router: ReviewRouterInput
    private lateinit var binding: ActivityReviewBinding
    private lateinit var reviewOutputFile: File

    private var mediaPlayer: MediaPlayer? = null
    private var settingAlertDialog: AlertDialog? = null
    private var progressUpdateRunnable: Runnable? = null
    private val progressUpdateHandler = Handler(Looper.getMainLooper())
    private val mainHandler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReviewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        configureView()
        ReviewConfiguration.configure(this)
        reviewOutputFile = File(filesDir.absolutePath + "/review_output.mp4")
        interactor.initialize(reviewOutputFile.absolutePath)
    }

    fun configure(interactor: ReviewInteractorInput, router: ReviewRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.progressLoaderAnimation.setDbAnimation("logo-loader.json")
        binding.progressLoaderAnimation.repeatMode = 1
        binding.progressLoaderAnimation.repeatCount = -1
        binding.progressLoaderAnimation.playAnimation()
        setActiveTabItem(isNativeSpeaker = false, needInitializeText = true)
        binding.videoView.setOnPreparedListener(this)
        binding.videoView.setOnCompletionListener(this)
        binding.videoView.setOnClickListener {
            try {
                if (mediaPlayer?.isPlaying == true) {
                    interactor.requestPause()
                } else {
                    interactor.requestPlay()
                }
            } catch (_: Exception) {
            }
        }
        binding.tabLayout.addOnTabSelectedListener(this)
        binding.seekBar.setOnSeekBarChangeListener(this)
        binding.closeButton.setOnClickListener { interactor.requestClose() }
        binding.settingButton.setOnClickListener { interactor.requestSettingMenu() }
        binding.playButton.setOnClickListener { interactor.requestPlay() }
        binding.playAgainButton.setOnClickListener { interactor.requestWatchAgain() }
        binding.forward.setOnClickListener {
            val player = mediaPlayer ?: return@setOnClickListener
            interactor.requestSeekOn(10000, player.currentPosition, player.duration)
        }
        binding.backward.setOnClickListener {
            val player = mediaPlayer ?: return@setOnClickListener
            interactor.requestSeekOn(-10000, player.currentPosition, player.duration)
        }
        progressUpdateRunnable = Runnable {
            val isPlaying = try {
                mediaPlayer?.isPlaying == true
            } catch (_: Exception) {
                false
            }
            if (!isPlaying) {
                progressUpdateHandler.removeCallbacks(progressUpdateRunnable!!)
                return@Runnable
            }
            val currentPosition = mediaPlayer?.currentPosition ?: 0
            val duration = mediaPlayer?.duration ?: -1
            interactor.notifyProgressWasUpdated(currentPosition, duration)
            progressUpdateHandler.postDelayed(progressUpdateRunnable!!, 40)
        }
    }

    override fun displayLoadingProgress(progress: Int, label: String, description: String) {
        mainHandler.post {
            if (binding.progressLoaderContainer.visibility == View.GONE) {
                binding.progressLoaderContainer.visibility = View.VISIBLE
                binding.progressLoaderAnimation.pauseAnimation()
                binding.progressLoaderAnimation.visibility = View.GONE
            }
            binding.progressBar.progress = progress
            binding.progressBarLabel.text = label
            binding.progressBarDescription.text = description
        }
    }

    override fun displayVideo(uri: Uri, isNative: Boolean) {
        mediaPlayer?.stop()
        mediaPlayer = null
        binding.loader.visibility = View.GONE
        try {
            binding.videoView.setVideoURI(uri)
        } catch (_: Exception) {
        }
        setActiveTabItem(isNative, needInitializeText = false)
    }

    override fun play() {
        progressUpdateRunnable?.let { progressUpdateHandler.post(it) }
        binding.videoView.start()
        binding.playButton.visibility = View.GONE
        if (binding.playAgainContainer.visibility == View.VISIBLE) {
            binding.playAgainContainer.visibility = View.GONE
        }
    }

    override fun pause() {
        progressUpdateRunnable?.let { progressUpdateHandler.removeCallbacks(it) }
        binding.videoView.pause()
        binding.playButton.visibility = View.VISIBLE
        if (binding.playAgainContainer.visibility == View.VISIBLE) {
            binding.playAgainContainer.visibility = View.GONE
        }
    }

    override fun close() {
        router.close()
    }

    override fun seekTo(millis: Int) {
        interactor.requestPause()
        mediaPlayer?.seekTo(millis)
    }

    override fun displayProgress(progress: Int) {
        binding.seekBar.progress = progress
    }

    override fun displaySettingMenu(
        active: Boolean,
        translation: Boolean,
        parentPhrases: Boolean,
        translationIsNeeded: Boolean
    ) {
        if (active) {
            showSettingDialog(translation, parentPhrases, translationIsNeeded)
        } else {
            settingAlertDialog?.dismiss()
            settingAlertDialog = null
        }
    }

    override fun displaySubtitles(subtitles: SubtitlesService.Subtitles) {
        binding.subtitle.text = subtitles.original
        binding.subtitleTranslation.text = subtitles.translation
        if (subtitles.original.isEmpty()) {
            binding.subtitle.visibility = View.GONE
        } else {
            binding.subtitle.visibility = View.VISIBLE
        }
        if (subtitles.translation.isEmpty()) {
            binding.subtitleTranslation.visibility = View.GONE
        } else {
            binding.subtitleTranslation.visibility = View.VISIBLE
        }
    }

    override fun displayRecognitionPhrase(spannable: Spannable) {
        binding.subtitle.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun displayIssueReportModal(episodeId: Int) {
        router.openIssueReportModal(episodeId)
    }

    override fun onPrepared(mp: MediaPlayer?) {
        if (mp == null) {
            return
        }
        mediaPlayer = mp
        mp.setOnSeekCompleteListener(this)
        if (EpisodeMedia.isAudioOnly(mp.videoWidth, mp.videoHeight)) {
            // Audio-only episode: the episode picture stands in for the video.
            if (binding.audioCover.visibility != View.VISIBLE) {
                val episode: EpisodeInfoData? = intent.getParcelableExtra(EPISODE_EXTRA)
                if (episode != null) EpisodeMedia.showCover(lifecycleScope, binding.audioCover, episode.id)
            }
        } else if (binding.videoView.width > 0 && binding.videoView.height > 0) {
            binding.audioCover.visibility = View.GONE
            val videoWidth = mp.videoWidth.toFloat()
            val videoHeight = mp.videoHeight.toFloat()
            val videoAspect = videoWidth / videoHeight
            val viewWidth = binding.videoView.width.toFloat()
            val viewHeight = binding.videoView.height.toFloat()
            val scale = videoAspect / (viewWidth / viewHeight)
            if (scale >= 1.0f) {
                binding.videoView.scaleX = scale
            } else {
                binding.videoView.scaleY = 1.0f / scale
            }
        }
        interactor.requestPlay()
    }

    override fun onCompletion(mp: MediaPlayer?) {
        interactor.notifyVideoFinished()
    }

    override fun onSeekComplete(mp: MediaPlayer?) {
        interactor.notifySeekingWasCompleted()
        interactor.requestPlay()
    }

    override fun onTabSelected(tab: TabLayout.Tab?) {
        val isNativeTab = tab == binding.tabLayout.getTabAt(1)
        interactor.requestToChangeVideo(isNativeTab)
    }

    override fun onTabUnselected(tab: TabLayout.Tab?) {
    }

    override fun onTabReselected(tab: TabLayout.Tab?) {
    }

    override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
    }

    override fun onStartTrackingTouch(seekBar: SeekBar?) {
        interactor.requestPause()
    }

    override fun onStopTrackingTouch(seekBar: SeekBar?) {
        val player = mediaPlayer ?: return
        try {
            interactor.requestSeekTo(binding.seekBar.progress / 1000, player.duration)
        } catch (_: Exception) {
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        interactor.requestPause()
        mediaPlayer = null
        try {
            reviewOutputFile.delete()
        } catch (_: Exception) {
        }
    }

    override fun onPause() {
        super.onPause()
        interactor.requestPause()
    }

    private fun setActiveTabItem(isNativeSpeaker: Boolean, needInitializeText: Boolean) {
        val leftBinding = TabLayoutBinding.bind(binding.tabLayout.getTabAt(0)!!.customView!!)
        val rightBinding = TabLayoutBinding.bind(binding.tabLayout.getTabAt(1)!!.customView!!)
        if (needInitializeText) {
            rightBinding.label.text = resources.getString(R.string.screen_practice_review_voice_actor)
            leftBinding.label.text = resources.getString(R.string.screen_practice_review_voice_my)
        }
        if (isNativeSpeaker) {
            leftBinding.container.setBackgroundResource(R.drawable.change_speeker_left)
            rightBinding.container.setBackgroundResource(R.drawable.change_speeker_right_active)
            leftBinding.label.setTextColor(resources.getColor(R.color.text_label01))
            rightBinding.label.setTextColor(resources.getColor(R.color.text_label07))
        } else {
            leftBinding.container.setBackgroundResource(R.drawable.change_speeker_left_active)
            rightBinding.container.setBackgroundResource(R.drawable.change_speeker_right)
            leftBinding.label.setTextColor(resources.getColor(R.color.text_label07))
            rightBinding.label.setTextColor(resources.getColor(R.color.text_label01))
        }
    }

    private fun showSettingDialog(
        translation: Boolean,
        parentPhrases: Boolean,
        translationIsNeeded: Boolean
    ) {
        val builder = AlertDialog.Builder(this, R.style.SettingAlertDialog)
        val menuBinding = MenuEpisodeSettingBinding.inflate(LayoutInflater.from(this), null, false)
        menuBinding.root.minimumWidth = getFullScreenSize().width
        menuBinding.root.setPadding(
            menuBinding.root.paddingLeft,
            menuBinding.root.paddingTop,
            menuBinding.root.paddingRight,
            getSystemInsets().bottom
        )
        menuBinding.switchParentPhrases.isChecked = parentPhrases
        menuBinding.switchTranslations.isChecked = translation
        menuBinding.switchParentPhrases.setOnCheckedChangeListener { _, checked ->
            interactor.switchPhrases(checked)
        }
        menuBinding.switchTranslations.setOnCheckedChangeListener { _, checked ->
            interactor.switchTranslations(checked)
        }
        if (!translationIsNeeded) {
            menuBinding.translationContainer.visibility = View.GONE
            menuBinding.dividerTop.visibility = View.GONE
        }
        menuBinding.issueContainer.setOnClickListener { interactor.reportIssue() }
        builder.setView(menuBinding.root)
        val dialog = builder.create()
        settingAlertDialog = dialog
        dialog.window?.let { window ->
            WindowCompat.enableEdgeToEdge(window)
            val controller = WindowCompat.getInsetsController(window, window.decorView)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                window.isNavigationBarContrastEnforced = false
            }
        }
        dialog.setOnDismissListener { interactor.notifySettingMenuDismissed() }
        dialog.show()
        dialog.window?.setGravity(Gravity.BOTTOM)
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val EPISODE_EXTRA = "EPISODE_EXTRA"
        const val EPISODE_MODE_EXTRA = "EPISODE_MODE_EXTRA"
    }
}
