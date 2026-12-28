package com.lolaspeak.lolaspeak.modules.tips.activity

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.Manifest
import android.animation.Animator
import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.text.Spannable
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.core.animation.addListener
import androidx.core.view.WindowCompat
import androidx.core.view.isVisible
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.exoplayer.ExoPlayer
import com.airbnb.lottie.LottieDrawable
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.ActivityTipsBinding
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.tips.TipsConfigurator
import com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed
import com.lolaspeak.lolaspeak.modules.tips.router.TipsRouterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory
import com.permissionx.guolindev.PermissionX
import com.skydoves.balloon.BalloonAlign
import java.util.Date
import java.util.Locale
import java.util.UUID
import androidx.core.net.toUri
import com.lolaspeak.lolaspeak.networking.OfflineMode

class TipsActivity : LocalizedActivity(), TipsActivityInput, FeedbackFragment.DismissListener {

    private var lastTouchMillis = 0L
    private lateinit var interactor: TipsInteractorInput
    private lateinit var router: TipsRouterInput
    private lateinit var binding: ActivityTipsBinding
    private var settingAlertDialog: AlertDialog? = null
    private var player: ExoPlayer? = null
    private var progressUpdateHandler = Handler(Looper.getMainLooper())
    private var congratulateSound: MediaPlayer? = null
    private var nextVideButtonAnimator: ObjectAnimator? = null
    private var speakAnimate = false
    private var subtitleText = ""
    private var seekByTouchingScreenSides = false
    private var textToSpeech: TextToSpeech? = null
    private var favoritesOpen = false
    private var favoritesJustClosed = false

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val data = result.data!!
                val packId = data.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
                val collectionKind = data.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA) as? WordsCollectionKind
                if (collectionKind != null) {
                    interactor.requestAddToFavorites(collectionKind, packId)
                }
            } else {
                favoritesJustClosed = true
                favoritesOpen = false
            }
        }

    private val favoritesResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            favoritesJustClosed = true
            favoritesOpen = false
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTipsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        TipsConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: TipsInteractorInput, router: TipsRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        textToSpeech = TextToSpeech(this) { status ->
            if (status != TextToSpeech.ERROR) {
                textToSpeech?.language = Locale.US
            }
        }

        binding.favoritesButton.setOnClickListener {
            interactor.requestWordsCollectionSelector()
        }
        binding.subtitle.setWordClickListener { word, _ ->
            interactor.onWordClicked(word)
        }

        Glide.with(this).asGif().load(R.drawable.fire_animation).into(binding.fire)

        binding.speedButton.setOnClickListener { interactor.requestUpdateSpeed() }
        binding.closeButton.setOnClickListener { interactor.closeButtonClicked() }
        binding.settingButton.setOnClickListener { interactor.requestSettingsMenu() }
        binding.mic.setOnClickListener { interactor.requestRecognition() }
        binding.rewindBack.setOnClickListener { interactor.requestRewindBackward() }
        binding.rewindForward.setOnClickListener { interactor.requestRewindForward() }

        @SuppressLint("ClickableViewAccessibility")
        binding.videoSurfaceView.setOnTouchListener { view, event ->
            if (binding.loader.isVisible) return@setOnTouchListener true

            if (event.action == MotionEvent.ACTION_UP) {
                interactor.requestPlay()
                if (seekByTouchingScreenSides && Date().time - lastTouchMillis < TOUCH_DELAY) {
                    val widthDelta = (view.width / 2).toFloat() - event.x
                    if (widthDelta * resources.layoutDirectionSign > 0f) {
                        interactor.requestPrevVideo()
                    } else {
                        interactor.requestNextVideo()
                    }
                }
            }
            if (event.action == MotionEvent.ACTION_DOWN) {
                lastTouchMillis = Date().time
                interactor.requestPause()
            }
            true
        }

        player = ExoPlayerFactory.create(this).also { exoPlayer ->
            exoPlayer.setVideoSurfaceView(binding.videoSurfaceView)
            exoPlayer.addListener(object : Player.Listener {
                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    if (isPlaying) {
                        getCurrentPlayerPosition()
                    } else {
                        progressUpdateHandler.removeCallbacksAndMessages(null)
                    }
                }

                override fun onPlaybackStateChanged(playbackState: Int) {
                    when (playbackState) {
                        Player.STATE_ENDED -> interactor.requestNextVideo()
                        Player.STATE_READY -> {
                            binding.videoSurfaceView.alpha = 1f
                            binding.loader.visibility = View.GONE
                            binding.loader.background = null
                            interactor.requestPlay()
                        }
                    }
                }

                override fun onVideoSizeChanged(videoSize: VideoSize) {
                    super.onVideoSizeChanged(videoSize)
                    var width = (videoSize.width * videoSize.pixelWidthHeightRatio) / videoSize.height
                    val viewRatio = binding.videoSurfaceView.width.toFloat() / binding.videoSurfaceView.height
                    width /= viewRatio
                    try {
                        if (width >= 1f) {
                            binding.videoSurfaceView.scaleX = width
                        } else {
                            binding.videoSurfaceView.scaleY = 1f / width
                        }
                    } catch (_: Exception) {
                    }
                }
            })
        }

        binding.micAnimation.setDbAnimation("DancingDots.json")
        binding.micAnimation.repeatMode = LottieDrawable.RESTART
        binding.micAnimation.repeatCount = LottieDrawable.INFINITE
        binding.micAnimation.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animator: Animator) = Unit
            override fun onAnimationEnd(animator: Animator) = Unit
            override fun onAnimationCancel(animator: Animator) = Unit
            override fun onAnimationRepeat(animator: Animator) {
                if (speakAnimate) {
                    binding.micAnimation.setDbAnimation("Amplitude.json")
                } else {
                    binding.micAnimation.setDbAnimation("DancingDots.json")
                }
                binding.micAnimation.playAnimation()
            }
        })
        binding.micAnimation.playAnimation()

        binding.nextVideoContainer.playAgainButton.setOnClickListener {
            interactor.playAgain()
        }
        binding.nextVideoContainer.nextVideoPlayButton.setOnClickListener {
            interactor.requestNextRecommendedVideo()
        }
    }

    private fun getCurrentPlayerPosition() {
        val exoPlayer = player
        if (exoPlayer != null && exoPlayer.isPlaying && exoPlayer.duration > 0) {
            interactor.setProgress(
                exoPlayer.currentPosition.toInt(),
                exoPlayer.duration.toInt(),
            )
            progressUpdateHandler.postDelayed(
                { getCurrentPlayerPosition() },
                POLL_INTERVAL_MS,
            )
        }
    }

    override fun displayTipsCount(count: Int) {
        binding.progressBar.visibility = View.VISIBLE
        binding.progressBar.configure(count)
    }

    override fun displayVideo(src: String) {
        if (OfflineMode.isRemoteUrl(src)) return   // offline: a CDN video cannot be played
        val mediaItem = MediaItem.fromUri(src.toUri())
        player?.playWhenReady = false
        player?.setMediaItem(mediaItem)
        player?.prepare()
    }

    override fun displayProgress(idx: Int, progress: Int) {
        binding.progressBar.setProgress(idx, progress)
        binding.progressBottom.progress = progress
    }

    override fun displayTitle(title: String) {
        binding.titleLabel.text = title
    }

    override fun setSeekByTouchingScreenSides(enabled: Boolean) {
        seekByTouchingScreenSides = enabled
    }

    override fun play() {
        val exoPlayer = player ?: return
        if (!exoPlayer.isPlaying) exoPlayer.play()
    }

    override fun pause() {
        val exoPlayer = player ?: return
        if (exoPlayer.isPlaying) exoPlayer.pause()
    }

    override fun closeModule() {
        router.closeModule()
    }

    override fun displayMicButtonState(visibility: Int) {
        binding.mic.visibility = visibility
    }

    override fun displayRecognitionProgressState(visibility: Int) {
        binding.recognitionProgressContainer.visibility = visibility
        binding.micAnimationContainer.visibility = visibility
    }

    override fun displaySubtitleText(text: String) {
        subtitleText = text
        binding.subtitle.text = text
    }

    override fun displaySubtitleState(visibility: Int) {
        binding.subtitleContainer.visibility = visibility
    }

    override fun displayTranslationText(text: String) {
        binding.subtitleTranslation.text = text
    }

    override fun displayTranslationState(visibility: Int) {
        binding.subtitleTranslation.visibility = visibility
    }

    override fun displaySubtitleStyles(color: Int, background: Int, favoritesButtonRes: Int) {
        binding.subtitleContainer.setBackgroundResource(background)
        binding.subtitle.setTextColor(color)
        binding.favoritesButton.setImageResource(favoritesButtonRes)
    }

    override fun displayFavoritesButtonState(enabled: Boolean) {
        binding.favoritesButton.isEnabled = enabled
        if (!enabled) {
            binding.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_gray_24)
        }
    }

    override fun displayRecognitionProgress(progress: Float) {
        binding.arcProgress.progress = progress
    }

    override fun displayRecognitionAnimation(isHear: Boolean) {
        speakAnimate = isHear
    }

    override fun displayRecognitionPhrases(spannable: Spannable) {
        binding.subtitle.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun seekVideoTo(millis: Int) {
        player?.seekTo(millis.toLong())
    }

    override fun displayRateState(playbackSpeed: TipsPlaybackSpeed) {
        binding.speedButton.setText(playbackSpeed.textRes)
        binding.speedButton.setCompoundDrawablesRelativeWithIntrinsicBounds(
            0,
            0,
            playbackSpeed.iconRes,
            0,
        )
        player?.setPlaybackSpeed(playbackSpeed.value)
    }

    override fun displaySettingsMenu(
        subtitles: Boolean,
        translations: Boolean,
        translationIsNeeded: Boolean,
    ) {
        val builder = AlertDialog.Builder(this, R.style.SettingAlertDialog)
        val dialogBinding = MenuEpisodeSettingBinding.inflate(
            LayoutInflater.from(this),
            null,
            false,
        )
        dialogBinding.root.minimumWidth = getFullScreenSize().width
        dialogBinding.root.setPadding(
            dialogBinding.root.paddingLeft,
            dialogBinding.root.paddingTop,
            dialogBinding.root.paddingRight,
            getSystemInsets().bottom,
        )
        dialogBinding.switchParentPhrases.isChecked = subtitles
        dialogBinding.switchTranslations.isChecked = translations
        dialogBinding.switchParentPhrases.setOnCheckedChangeListener { _, checked ->
            interactor.requestChangeSubtitlesState(checked)
        }
        dialogBinding.switchTranslations.setOnCheckedChangeListener { _, checked ->
            interactor.requestChangeTranslationsState(checked)
        }
        if (!translationIsNeeded) {
            dialogBinding.translationContainer.visibility = View.GONE
            dialogBinding.dividerTop.visibility = View.GONE
        }
        dialogBinding.issueContainer.setOnClickListener { interactor.reportIssue() }
        builder.setView(dialogBinding.root)
        val dialog = builder.create()
        settingAlertDialog = dialog
        val window = dialog.window
        if (window != null) {
            WindowCompat.enableEdgeToEdge(window)
            val controller = WindowCompat.getInsetsController(window, window.decorView)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                window.isNavigationBarContrastEnforced = false
            }
        }
        try {
            dialog.show()
            dialog.window?.setGravity(Gravity.BOTTOM)
            dialog.window?.setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
            )
            dialog.setOnCancelListener {
                interactor.requestPlay()
                interactor.requestStartNextVideoTimer()
            }
        } catch (_: WindowManager.BadTokenException) {
        }
    }

    override fun congratulate() {
        binding.fire.visibility = View.VISIBLE
        binding.fire.performHapticFeedback()
        if (congratulateSound == null) {
            congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        }
        congratulateSound?.start()
        congratulateSound?.setOnCompletionListener {
            binding.fire.visibility = View.GONE
        }
    }

    override fun textToSpeech(word: String) {
        textToSpeech?.speak(word, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    override fun setTextToSpeechEnabled(value: Boolean) {
        binding.subtitle.isEnabled = value
    }

    override fun displayIssueReportModal(tipId: Int, contentType: IssueReportSource) {
        settingAlertDialog?.dismiss()
        settingAlertDialog = null
        router.openIssueReportModal(tipId, contentType)
    }

    override fun displayPermissionsRequest() {
        checkPermission(Manifest.permission.RECORD_AUDIO) { granted ->
            if (granted) {
                interactor.onPermissionsGranted()
            } else {
                interactor.closeModule()
            }
        }
    }

    override fun displaySettingsButton(visible: Boolean) {
        binding.settingButton.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayFavoritesButton(visible: Boolean) {
        binding.favoritesButton.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun setFinishedTipsCountResult(count: Int) {
        val intent = Intent()
        intent.putExtra(FINISHED_TIPS_COUNT_EXTRA, count)
        setResult(RESULT_OK, intent)
    }

    override fun showNextVideoModal() {
        binding.videoSurfaceView.alpha = 0f
        binding.nextVideoContainer.root.visibility = View.VISIBLE
    }

    override fun hideNextVideoModal() {
        binding.nextVideoContainer.root.visibility = View.GONE
    }

    override fun bindNextVideoModalData(nextVideo: TipsNextVideo) {
        DownloadImageTask.preload(this, nextVideo.coverImage)
        DownloadImageTask(binding.nextVideoContainer.nextVideoCoverImage)
            .execute(nextVideo.coverImage, false)
        binding.nextVideoContainer.nextVideoPackTitle.text = nextVideo.packTitle
        binding.nextVideoContainer.nextVideoName.text = nextVideo.name
    }

    override fun startNextVideoTimer() {
        stopNextVideoTimer()
        nextVideButtonAnimator = ObjectAnimator.ofInt(
            binding.nextVideoContainer.nextVideButtonProgress,
            "progress",
            0,
            1000,
        )
        nextVideButtonAnimator?.duration = 3_000L
        nextVideButtonAnimator?.addListener(
            onEnd = {
                interactor.requestNextRecommendedVideo()
            },
        )
        nextVideButtonAnimator?.start()
    }

    override fun stopNextVideoTimer() {
        nextVideButtonAnimator?.removeAllListeners()
        nextVideButtonAnimator?.cancel()
        nextVideButtonAnimator = null
        binding.nextVideoContainer.nextVideButtonProgress.progress = 0
    }

    override fun displayFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        tipId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        router.openFavoritesScreen(
            favoritesResultLauncher,
            phraseId,
            phraseText,
            phraseTranslation,
            wordsAddedSource,
            tipId,
            episodeId,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun displaySlowDownTooltip() {
        ModalTextTooltip(
            this,
            this,
            binding.speedButton,
            BalloonAlign.TOP,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ModalTextTooltip.HighlightShape.ROUND_RECT,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.video_hint_slow_down,
        ).setOnDismissListener {
            interactor.requestPlay()
        }.show()
    }

    override fun displayWordsCollectionSelector() {
        favoritesOpen = true
        router.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    private fun checkPermission(permission: String, result: (Boolean) -> Unit) {
        val builder = PermissionX.init(this)
            .permissions(permission)
            .onExplainRequestReason { scope, deniedList ->
                scope.showRequestReasonDialog(
                    deniedList,
                    getString(R.string.screen_chats_enable_permissions),
                    getString(R.string.common_ok),
                    getString(R.string.common_cancel),
                )
            }
            .onForwardToSettings { scope, deniedList ->
                scope.showForwardToSettingsDialog(
                    deniedList,
                    getString(R.string.screen_chats_enable_permissions_in_settings),
                    getString(R.string.common_settings),
                    getString(R.string.common_cancel),
                )
            }
        try {
            builder.request { granted, _, _ ->
                result(granted)
            }
        } catch (_: Exception) {
            result(false)
        }
    }

    override fun displayLoaderState(showLoader: Boolean) {
        binding.loader.isVisible = showLoader
    }

    override fun onPause() {
        super.onPause()
        interactor.requestStopNextVideoTimer()
        interactor.requestPause()
    }

    override fun onResume() {
        super.onResume()
        if (!favoritesOpen) {
            interactor.requestStartNextVideoTimer()
            if (favoritesJustClosed) {
                favoritesJustClosed = false
                interactor.favoritesClosed()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
        interactor.requestPause()
        player?.stop()
        player?.release()
        player = null
    }

    override fun onFeedbackDialogDismissed() {
        interactor.requestPlay()
        interactor.requestStartNextVideoTimer()
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val FINISHED_TIPS_COUNT_EXTRA = "FINISHED_TIPS_COUNT_EXTRA"
        const val SHOW_FAVORITES_EXTRA = "SHOW_FAVORITES_EXTRA"
        const val SHOW_SETTINGS_EXTRA = "SHOW_SETTINGS_EXTRA"
        const val TAG = "TipsActivity"
        const val TIPS_DATA_EXTRA = "TIPS_DATA_EXTRA"
        const val TIPS_SOURCE_EXTRA = "TIPS_SOURCE_EXTRA"
        const val TIP_ID_EXTRA = "TIP_ID_EXTRA"
        const val UNIT_ID_EXTRA = "UNIT_ID_EXTRA"

        private const val POLL_INTERVAL_MS = 40L
        private const val TOUCH_DELAY = 500
    }
}
